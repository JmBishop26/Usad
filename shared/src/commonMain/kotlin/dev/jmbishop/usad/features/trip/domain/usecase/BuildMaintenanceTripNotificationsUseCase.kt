package dev.jmbishop.usad.features.trip.domain.usecase

import dev.jmbishop.usad.core.common.util.toTitleCase
import dev.jmbishop.usad.features.dashboard.data.mapper.toMaintenanceItemModel
import dev.jmbishop.usad.features.maintenance.domain.repository.MaintenanceRepository
import dev.jmbishop.usad.features.maintenance.ui.enums.MaintenanceStatus
import dev.jmbishop.usad.features.notification.domain.model.AppNotificationModel
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit
import dev.jmbishop.usad.features.vehicle.domain.exceptions.VehicleNotFoundException
import dev.jmbishop.usad.features.vehicle.domain.repository.VehicleRepository
import kotlinx.coroutines.flow.first

class BuildMaintenanceTripNotificationsUseCase(
    private val maintenanceRepository: MaintenanceRepository,
    private val vehicleRepository: VehicleRepository,
) {
    suspend operator fun invoke(
        installationId: String,
        vehicleId: Long,
        preferredDistanceUnit: DistanceUnit,
    ): List<AppNotificationModel> {
        val vehicle = vehicleRepository.getVehicleById(
            installationId = installationId,
            vehicleId = vehicleId
        ) ?: throw VehicleNotFoundException()

        val maintenanceList = maintenanceRepository
            .observeMaintenanceWithRecordsList(vehicleId)
            .first()

        val notifications = mutableListOf<AppNotificationModel>()

        maintenanceList.forEachIndexed { index, maintenance ->
            val itemModel = maintenance.toMaintenanceItemModel(
                preferredDistanceUnit = preferredDistanceUnit,
                currentOdometerInMeters = vehicle.odometerInMeter
            )

            if (
                itemModel.progressPercentage >= 0.85f ||
                itemModel.status == MaintenanceStatus.OVERDUE
            ) {
                val notification = itemModel.status.toNotificationModel(
                    maintenanceId = itemModel.id,
                    maintenanceName = itemModel.name.toTitleCase()
                )

                notifications.add(
                    AppNotificationModel(
                        id = index,
                        title = notification.title,
                        message = notification.message,
                        vehicleId = vehicleId,
                        type = notification.type,
                        maintenanceId = itemModel.id
                    )
                )
            }
        }

        return notifications
    }
}
