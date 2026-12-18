package dev.jmbishop.usad.features.dashboard.data.mapper

import dev.jmbishop.usad.core.common.util.meterToUnit
import dev.jmbishop.usad.core.common.util.meterToUnitPh
import dev.jmbishop.usad.features.dashboard.domain.model.DashboardDataModel
import dev.jmbishop.usad.features.dashboard.domain.model.MileageCardData
import dev.jmbishop.usad.features.dashboard.domain.model.TripCardData
import dev.jmbishop.usad.features.maintenance.domain.model.MaintenanceItemModel
import dev.jmbishop.usad.features.maintenance.domain.model.MaintenanceWithRecordsModel
import dev.jmbishop.usad.features.maintenance.ui.enums.MaintenanceStatus
import dev.jmbishop.usad.features.trip.domain.enums.TripStatus
import dev.jmbishop.usad.features.trip.domain.enums.TripTrackingType
import dev.jmbishop.usad.features.trip.domain.model.TripModel
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit
import dev.jmbishop.usad.features.vehicle.domain.model.VehicleWithDetailsModel
import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Clock
import kotlin.time.Duration

fun VehicleWithDetailsModel.toDashboardDataModel(
    preferredDistanceUnit: DistanceUnit
): DashboardDataModel {
    val vehicleModel = this.vehicle

    // Map maintenance items once
    val allMaintenanceItems = this.maintenanceList.map {
        it.toMaintenanceItemModel(
            preferredDistanceUnit = preferredDistanceUnit,
            currentOdometerInMeters = vehicleModel.odometerInMeter
        )
    }

    val priorityMaintenanceItemList = allMaintenanceItems
        .filter { it.status == MaintenanceStatus.OVERDUE }
        .sortedByDescending { it.overdueDistance }

    val maintenanceItemModelList = allMaintenanceItems
        .filter { it.status != MaintenanceStatus.OVERDUE }
        .sortedWith(
            compareBy<MaintenanceItemModel> {
                when (it.status) {
                    MaintenanceStatus.DUE -> 0
                    MaintenanceStatus.UPCOMING -> 1
                    MaintenanceStatus.OVERDUE -> 2
                }
            }.thenBy { it.remainingDistance }
        )

    return DashboardDataModel(
        preferredDistanceUnit = preferredDistanceUnit,
        mileageCardData = MileageCardData(
            currentOdometer = vehicleModel.odometerInMeter
                .meterToUnit(preferredDistanceUnit),
            lastUpdatedAt = vehicleModel.updatedAt,
            priorityMaintenanceItemModelList = priorityMaintenanceItemList
        ),
        maintenanceItemModelList = maintenanceItemModelList,
        tripCardData = tripList.toTripCardData(preferredDistanceUnit = preferredDistanceUnit)
    )
}

fun MaintenanceWithRecordsModel.toMaintenanceItemModel(
    preferredDistanceUnit: DistanceUnit,
    currentOdometerInMeters: Long
): MaintenanceItemModel {
    val maintenance = this.maintenance

    val latestRecord = records.maxByOrNull {
        it.performedAt
    }

    val startingOdometerInMeters =
        latestRecord?.odometerInMeters ?: maintenance.startingOdometerInMeters

    val usedDistanceInMeters =
        (currentOdometerInMeters - startingOdometerInMeters).coerceAtLeast(0L)

    val remainingDistanceInMeters =
        (maintenance.intervalInMeters - usedDistanceInMeters).coerceAtLeast(0L)

    val overdueDistanceInMeters =
        (usedDistanceInMeters - maintenance.intervalInMeters).coerceAtLeast(0L)

    val progressPercentage = if (maintenance.intervalInMeters > 0L) {
        (usedDistanceInMeters.toFloat() / maintenance.intervalInMeters)
            .coerceIn(0f, 1f)
    } else {
        0f
    }

    val status = MaintenanceStatus.getStatusFromDistance(
        usedDistanceInMeters = usedDistanceInMeters,
        intervalInMeters = maintenance.intervalInMeters
    )

    return MaintenanceItemModel(
        id = maintenance.id,
        name = maintenance.name,
        usedDistance = usedDistanceInMeters.meterToUnit(preferredDistanceUnit),
        interval = maintenance.intervalInMeters.meterToUnit(preferredDistanceUnit),
        remainingDistance = remainingDistanceInMeters.meterToUnit(preferredDistanceUnit),
        overdueDistance = overdueDistanceInMeters.meterToUnit(preferredDistanceUnit),
        status = status,
        progressPercentage = progressPercentage,
    )
}


fun List<TripModel>.toTripCardData(
    timeZone: TimeZone = TimeZone.currentSystemDefault(),
    today: LocalDate = Clock.System.now().toLocalDateTime(timeZone).date,
    preferredDistanceUnit: DistanceUnit,
): TripCardData {

    val completedTripsToday = filter { trip ->
        trip.startedAt.toLocalDateTime(timeZone).date == today && trip.status == TripStatus.COMPLETE
    }

    val automaticTripsToday = completedTripsToday.filter { trip ->
        trip.trackingType == TripTrackingType.GPS &&
                trip.endedAt != null &&
                trip.endedAt > trip.startedAt
    }

    val totalDistance = completedTripsToday.sumOf {
        it.distanceInMeters
    }

    val totalDuration = automaticTripsToday.fold(Duration.ZERO) { total, trip ->
        total + (trip.endedAt!! - trip.startedAt)
    }

    val automaticDistance = automaticTripsToday.sumOf {
        it.distanceInMeters
    }

    val averageSpeed = if (totalDuration > Duration.ZERO) {
        val metersPerSecond = automaticDistance.toDouble() /
                (totalDuration.inWholeMilliseconds / 1000.0)

        metersPerSecond.meterToUnitPh(preferredDistanceUnit)
    } else {
        0.0
    }

    return TripCardData(
        distance = totalDistance.meterToUnit(preferredDistanceUnit),
        rideDuration = totalDuration,
        averageSpeed = averageSpeed,
        tripCount = completedTripsToday.size
    )
}