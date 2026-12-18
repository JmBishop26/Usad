package dev.jmbishop.usad.features.maintenance.data.mapper

import dev.jmbishop.usad.core.common.util.meterToUnit
import dev.jmbishop.usad.core.common.util.unitToMeter
import dev.jmbishop.usad.features.maintenance.data.local.entity.MaintenanceEntity
import dev.jmbishop.usad.features.maintenance.data.local.entity.MaintenanceRecordEntity
import dev.jmbishop.usad.features.maintenance.data.local.entity.MaintenanceWithRecordsEntity
import dev.jmbishop.usad.features.maintenance.domain.model.MaintenanceItemModel
import dev.jmbishop.usad.features.maintenance.domain.model.MaintenanceModel
import dev.jmbishop.usad.features.maintenance.domain.model.MaintenanceRecordModel
import dev.jmbishop.usad.features.maintenance.domain.model.MaintenanceWithRecordsModel
import dev.jmbishop.usad.features.maintenance.ui.enums.MaintenanceStatus
import dev.jmbishop.usad.features.maintenance.ui.state.MaintenanceItemUIState
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit
import kotlin.time.Clock
import kotlin.time.Instant

fun MaintenanceEntity.toModel(): MaintenanceModel {
    return MaintenanceModel(
        id = id,
        vehicleId = vehicleId,
        name = name,
        description = description,
        startingOdometerInMeters = startingOdometerInMeters,
        intervalInMeters = intervalInMeters,
        isNotificationEnabled = isNotificationEnabled,
        isActive = isActive,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}

fun MaintenanceModel.toEntity(
    vehicleId: Long,
    startingOdometer: Long,
): MaintenanceEntity {
    return MaintenanceEntity(
        id = id,
        vehicleId = vehicleId,
        name = name,
        description = description,
        startingOdometerInMeters = startingOdometer,
        intervalInMeters = intervalInMeters,
        isNotificationEnabled = isNotificationEnabled,
        isActive = isActive,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}

fun MaintenanceRecordModel.toEntity(): MaintenanceRecordEntity {
    return MaintenanceRecordEntity(
        maintenanceId = maintenanceId,
        performedAt = performedAt,
        odometerInMeters = odometerInMeters,
        cost = cost,
        notes = notes,
        createdAt = createdAt
    )
}

fun MaintenanceRecordEntity.toModel(): MaintenanceRecordModel {
    return MaintenanceRecordModel(
        id = id,
        maintenanceId = maintenanceId,
        performedAt = performedAt,
        odometerInMeters = odometerInMeters,
        cost = cost,
        notes = notes,
        createdAt = createdAt
    )
}

fun MaintenanceWithRecordsEntity.toModel(): MaintenanceWithRecordsModel {
    return MaintenanceWithRecordsModel(
        maintenance = maintenance.toModel(),
        records = records.map { it.toModel() }
    )
}

fun MaintenanceItemUIState.toModel(
    currentTime: Instant = Clock.System.now(),
    intervalUnit: DistanceUnit,
    startingOdometer: Long,
): MaintenanceModel {
    return MaintenanceModel(
        name = name,
        startingOdometerInMeters = startingOdometer,
        intervalInMeters = interval.trim()
            .toLong()
            .unitToMeter(intervalUnit),
        createdAt = currentTime,
        updatedAt = currentTime
    )
}

fun MaintenanceModel.toMaintenanceItemModel(
    preferredDistanceUnit: DistanceUnit,
    currentOdometerInMeters: Long
): MaintenanceItemModel {
    val usedDistanceInMeters =
        (currentOdometerInMeters - startingOdometerInMeters).coerceAtLeast(0L)

    val remainingDistanceInMeters = (intervalInMeters - usedDistanceInMeters).coerceAtLeast(0L)

    val overdueDistanceInMeters = (usedDistanceInMeters - intervalInMeters).coerceAtLeast(0L)

    val progressPercentage = if (intervalInMeters > 0L) {
        (usedDistanceInMeters.toFloat() / intervalInMeters).coerceIn(0f, 1f)
    } else {
        0f
    }

    val status = MaintenanceStatus.getStatusFromDistance(
        usedDistanceInMeters = usedDistanceInMeters,
        intervalInMeters = intervalInMeters
    )

    return MaintenanceItemModel(
        id = id,
        name = name,
        usedDistance = usedDistanceInMeters.meterToUnit(preferredDistanceUnit),
        interval = intervalInMeters.meterToUnit(preferredDistanceUnit),
        remainingDistance = remainingDistanceInMeters.meterToUnit(preferredDistanceUnit),
        overdueDistance = overdueDistanceInMeters.meterToUnit(preferredDistanceUnit),
        status = status,
        progressPercentage = progressPercentage
    )
}