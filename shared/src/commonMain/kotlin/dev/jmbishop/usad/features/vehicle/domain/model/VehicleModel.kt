package dev.jmbishop.usad.features.vehicle.domain.model

import kotlin.time.Instant

data class VehicleModel(
    val id: Long = 0,
    val installationId: String,
    val vehicleName: String,
    val vehicleType: VehicleTypeModel,
    val brand: String? = null,
    val vehicleModel: String? = null,
    val odometerInMeter: Long,
    val isActive: Boolean = true,
    val createdAt: Instant,
    val updatedAt: Instant
)
