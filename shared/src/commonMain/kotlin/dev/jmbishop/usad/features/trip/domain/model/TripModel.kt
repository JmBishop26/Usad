package dev.jmbishop.usad.features.trip.domain.model

import dev.jmbishop.usad.features.trip.domain.enums.TripStatus
import dev.jmbishop.usad.features.trip.domain.enums.TripTrackingType
import kotlin.time.Instant

data class TripModel(
    val id: Long = 0,
    val vehicleId: Long,
    val distanceInMeters: Long = 0,
    val averageSpeedMps: Double = 0.0,
    val trackingType: TripTrackingType,
    val startedAt: Instant,
    val endedAt: Instant? = null,
    val status: TripStatus = TripStatus.IN_PROGRESS,
    val createdAt: Instant
)