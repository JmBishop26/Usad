package dev.jmbishop.usad.features.vehicle.domain.model

import dev.jmbishop.usad.features.vehicle.domain.enums.VehicleType

data class VehicleTypeModel(
    val id: Long,
    val type: VehicleType,
    val name: String,
    val isActive: Boolean
)
