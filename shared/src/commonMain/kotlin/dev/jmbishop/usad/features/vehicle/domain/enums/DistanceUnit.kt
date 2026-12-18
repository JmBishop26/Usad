package dev.jmbishop.usad.features.vehicle.domain.enums

enum class DistanceUnit(
    val longName: String,
    val speedUnit: String
) {
    KM(longName = "Kilometers", speedUnit = "kph"), MI(longName = "Miles", speedUnit = "mph")
}