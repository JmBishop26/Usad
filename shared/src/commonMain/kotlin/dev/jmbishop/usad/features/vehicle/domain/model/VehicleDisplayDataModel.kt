package dev.jmbishop.usad.features.vehicle.domain.model

import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit

data class VehicleDisplayDataModel(
    val vehicleModelList: List<VehicleModel>,
    val preferredDistanceUnit: DistanceUnit,
)
