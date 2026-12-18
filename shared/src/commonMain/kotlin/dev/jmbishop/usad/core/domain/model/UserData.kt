package dev.jmbishop.usad.core.domain.model

import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit

data class UserData(
    val id: Long,
    val installationId: String,
    val activeVehicleId: Long? = null,
    val preferredDistanceUnit: DistanceUnit = DistanceUnit.KM
)
