package dev.jmbishop.usad.features.notification.data.worker

import android.content.Context
import android.util.Log
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import dev.jmbishop.usad.core.common.util.toTitleCase
import dev.jmbishop.usad.core.domain.repository.UserDataRepository
import dev.jmbishop.usad.features.dashboard.data.mapper.toMaintenanceItemModel
import dev.jmbishop.usad.features.maintenance.domain.repository.MaintenanceRepository
import dev.jmbishop.usad.features.maintenance.ui.enums.MaintenanceStatus
import dev.jmbishop.usad.features.notification.data.datastore.MaintenanceNotificationStateDataStore
import dev.jmbishop.usad.features.notification.data.datastore.NotificationPreferencesDataStore
import dev.jmbishop.usad.features.notification.domain.model.AppNotificationModel
import dev.jmbishop.usad.features.notification.domain.repository.AppNotificationService
import dev.jmbishop.usad.features.notification.ui.enums.NotificationType
import dev.jmbishop.usad.features.vehicle.domain.repository.VehicleRepository
import kotlinx.coroutines.flow.first
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject
import kotlin.time.Clock

class MaintenanceReminderWorker(
    appContext: Context,
    params: WorkerParameters
) : CoroutineWorker(appContext, params), KoinComponent {

    private val userDataRepository: UserDataRepository by inject()
    private val vehicleRepository: VehicleRepository by inject()
    private val maintenanceRepository: MaintenanceRepository by inject()
    private val notificationPreferencesDataStore: NotificationPreferencesDataStore by inject()
    private val maintenanceNotificationStateDataStore: MaintenanceNotificationStateDataStore by inject()
    private val appNotificationService: AppNotificationService by inject()

    override suspend fun doWork(): Result {
        return try {
            runMaintenanceCheck()
            Result.success()
        } catch (e: Exception) {
            Log.e(TAG, "Failed running maintenance reminder worker", e)
            Result.retry()
        }
    }

    private suspend fun runMaintenanceCheck() {
        val notificationPreference = notificationPreferencesDataStore
            .preferences
            .first()
            .globalMaintenanceNotificationEnabled

        if (!notificationPreference) {
            return
        }

        val userData = userDataRepository.getUserData() ?: return
        val todayKey = Clock.System.now()
            .toLocalDateTime(TimeZone.currentSystemDefault())
            .date
            .toString()

        val vehicles = vehicleRepository.getVehicles(userData.installationId)

        vehicles.forEach { vehicle ->
            val maintenanceList = maintenanceRepository
                .observeMaintenanceWithRecordsList(vehicle.id)
                .first()

            maintenanceList.forEach { maintenanceWithRecords ->
                val maintenance = maintenanceWithRecords.maintenance

                if (!maintenance.isNotificationEnabled || !maintenance.isActive) {
                    return@forEach
                }

                val maintenanceItem = maintenanceWithRecords.toMaintenanceItemModel(
                    preferredDistanceUnit = userData.preferredDistanceUnit,
                    currentOdometerInMeters = vehicle.odometerInMeter
                )

                val shouldNotify = maintenanceItem.progressPercentage >= 0.85f ||
                        maintenanceItem.status == MaintenanceStatus.DUE ||
                        maintenanceItem.status == MaintenanceStatus.OVERDUE

                if (!shouldNotify) {
                    return@forEach
                }

                val wasAlreadyNotified = maintenanceNotificationStateDataStore
                    .wasNotifiedToday(
                        vehicleId = vehicle.id,
                        maintenanceId = maintenance.id,
                        dateKey = todayKey
                    )

                if (wasAlreadyNotified) {
                    return@forEach
                }

                appNotificationService.sendNotification(
                    AppNotificationModel(
                        id = "${vehicle.id}_${maintenance.id}".hashCode(),
                        maintenanceId = maintenance.id,
                        vehicleId = vehicle.id,
                        title = getNotificationTitle(maintenanceItem.status),
                        message = getNotificationMessage(
                            maintenanceName = maintenanceItem.name.toTitleCase(),
                            progressPercentage = maintenanceItem.progressPercentage,
                            status = maintenanceItem.status
                        ),
                        type = getNotificationType(maintenanceItem.status)
                    )
                )

                maintenanceNotificationStateDataStore.markAsNotifiedToday(
                    vehicleId = vehicle.id,
                    maintenanceId = maintenance.id,
                    dateKey = todayKey
                )
            }
        }
    }

    private fun getNotificationTitle(status: MaintenanceStatus): String {
        return when (status) {
            MaintenanceStatus.UPCOMING -> "Maintenance Reminder"
            MaintenanceStatus.DUE -> "Maintenance Due"
            MaintenanceStatus.OVERDUE -> "Maintenance Overdue"
        }
    }

    private fun getNotificationMessage(
        maintenanceName: String,
        progressPercentage: Float,
        status: MaintenanceStatus
    ): String {
        return when (status) {
            MaintenanceStatus.UPCOMING -> {
                val progress = (progressPercentage * 100).toInt()
                "$maintenanceName is at $progress% progress. Prepare to service it soon."
            }

            MaintenanceStatus.DUE ->
                "$maintenanceName reached its maintenance interval. Execute maintenance now."

            MaintenanceStatus.OVERDUE ->
                "$maintenanceName is overdue for maintenance. Execute maintenance as soon as possible."
        }
    }

    private fun getNotificationType(status: MaintenanceStatus): NotificationType {
        return when (status) {
            MaintenanceStatus.UPCOMING -> NotificationType.INFO
            MaintenanceStatus.DUE -> NotificationType.WARNING
            MaintenanceStatus.OVERDUE -> NotificationType.ERROR
        }
    }

    companion object {
        private const val TAG = "MaintenanceReminderWorker"
    }
}
