package dev.jmbishop.usad.features.trip.domain.model

data class LocationPointModel(
    val latitude: Double,
    val longitude: Double,
    val accuracyMeters: Float,
    val speedMps: Float,
    val timestamp: Long
)
