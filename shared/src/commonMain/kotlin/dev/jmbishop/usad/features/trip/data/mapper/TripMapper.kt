package dev.jmbishop.usad.features.trip.data.mapper

import dev.jmbishop.usad.core.common.util.unitToMeter
import dev.jmbishop.usad.features.trip.data.local.entity.TripEntity
import dev.jmbishop.usad.features.trip.domain.model.TripModel
import dev.jmbishop.usad.features.trip.manual.ui.state.AddTripUIState
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit
import kotlin.time.Clock

fun TripEntity.toModel(): TripModel {
    return TripModel(
        id = id,
        vehicleId = vehicleId,
        distanceInMeters = distanceInMeters,
        averageSpeedMps = averageSpeedMps,
        trackingType = trackingType,
        startedAt = startedAt,
        endedAt = endedAt,
        status = status,
        createdAt = createdAt
    )
}

fun TripModel.toEntity(): TripEntity {
    return TripEntity(
        id = id,
        vehicleId = vehicleId,
        distanceInMeters = distanceInMeters,
        averageSpeedMps = averageSpeedMps,
        trackingType = trackingType,
        startedAt = startedAt,
        endedAt = endedAt,
        status = status,
        createdAt = createdAt
    )
}

fun AddTripUIState.toModel(
    vehicleId: Long,
    preferredDistanceUnit: DistanceUnit,
): TripModel {
    return TripModel(
        vehicleId = vehicleId,
        distanceInMeters = distanceTraveled.trim().toLong().unitToMeter(preferredDistanceUnit),
        trackingType = tripTrackingType,
        startedAt = startedAt,
        endedAt = endedAt,
        status = tripStatus,
        createdAt = Clock.System.now(),
    )
}