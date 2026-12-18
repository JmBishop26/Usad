package dev.jmbishop.usad.features.trip.domain.usecase

import dev.jmbishop.usad.core.domain.repository.UserDataRepository
import dev.jmbishop.usad.features.notification.domain.model.AppNotificationModel
import dev.jmbishop.usad.features.trip.data.mapper.toModel
import dev.jmbishop.usad.features.trip.domain.repository.TripRepository
import dev.jmbishop.usad.features.trip.manual.ui.state.AddTripUIState
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit
import dev.jmbishop.usad.features.vehicle.domain.enums.OdometerUpdateReason

class AddManualTripUseCase(
    private val tripRepository: TripRepository,
    private val userDataRepository: UserDataRepository,
    private val buildMaintenanceTripNotificationsUseCase: BuildMaintenanceTripNotificationsUseCase,
) {
    suspend operator fun invoke(
        vehicleId: Long,
        preferredDistanceUnit: DistanceUnit,
        addTripUIState: AddTripUIState,
    ): List<AppNotificationModel> {
        val userData = userDataRepository.getUserData()
            ?: throw IllegalStateException("User data not found")

        val installationId = userData.installationId

        val tripModel = addTripUIState.toModel(
            vehicleId,
            preferredDistanceUnit
        )

        tripRepository.insertTripRecord(
            tripModel,
            OdometerUpdateReason.MANUAL_TRIP,
            installationId
        )

        return buildMaintenanceTripNotificationsUseCase(
            installationId = installationId,
            vehicleId = vehicleId,
            preferredDistanceUnit = preferredDistanceUnit
        )
    }
}