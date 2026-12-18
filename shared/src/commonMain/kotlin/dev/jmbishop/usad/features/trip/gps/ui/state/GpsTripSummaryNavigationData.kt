package dev.jmbishop.usad.features.trip.gps.ui.state

data class GpsTripSummaryNavigationData(
    val distanceInMeters: Long,
    val durationMillis: Long,
    val averageSpeedMps: Double,
    val startedAtEpochMillis: Long,
    val endedAtEpochMillis: Long,
    val preferredDistanceUnitName: String,
)
