package dev.jmbishop.usad.features.trip.domain.usecase

import dev.jmbishop.usad.core.domain.repository.UserDataRepository
import dev.jmbishop.usad.features.notification.domain.model.AppNotificationModel
import dev.jmbishop.usad.features.trip.domain.enums.TripStatus
import dev.jmbishop.usad.features.trip.domain.enums.TripTrackingType
import dev.jmbishop.usad.features.trip.domain.model.TripModel
import dev.jmbishop.usad.features.trip.domain.repository.TripRepository
import dev.jmbishop.usad.features.vehicle.domain.enums.OdometerUpdateReason
import kotlin.time.Clock
import kotlin.time.Instant

class AddGpsTripUseCase(
    private val tripRepository: TripRepository,
    private val userDataRepository: UserDataRepository,
    private val buildMaintenanceTripNotificationsUseCase: BuildMaintenanceTripNotificationsUseCase,
) {
    suspend operator fun invoke(
        vehicleId: Long,
        distanceInMeters: Long,
        averageSpeedMps: Double,
        startedAt: Instant,
        endedAt: Instant,
    ): List<AppNotificationModel> {
        val userData = userDataRepository.getUserData()
            ?: throw IllegalStateException("User data not found")

        tripRepository.insertTripRecord(
            tripModel = TripModel(
                vehicleId = vehicleId,
                distanceInMeters = distanceInMeters,
                averageSpeedMps = averageSpeedMps,
                trackingType = TripTrackingType.GPS,
                startedAt = startedAt,
                endedAt = endedAt,
                status = TripStatus.COMPLETE,
                createdAt = Clock.System.now()
            ),
            odometerUpdateReason = OdometerUpdateReason.AUTOMATIC_TRIP,
            installationId = userData.installationId
        )

        return buildMaintenanceTripNotificationsUseCase(
            installationId = userData.installationId,
            vehicleId = vehicleId,
            preferredDistanceUnit = userData.preferredDistanceUnit
        )
    }
}
