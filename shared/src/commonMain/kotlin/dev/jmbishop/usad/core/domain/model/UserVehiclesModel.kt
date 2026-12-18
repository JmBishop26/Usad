package dev.jmbishop.usad.core.domain.model

import dev.jmbishop.usad.features.vehicle.domain.model.VehicleModel

data class UserVehiclesModel(
    val userData: UserData,
    val vehicleList: List<VehicleModel>,
    val activeVehicle: VehicleModel
)