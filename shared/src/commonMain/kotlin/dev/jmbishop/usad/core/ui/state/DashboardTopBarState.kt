package dev.jmbishop.usad.core.ui.state

import dev.jmbishop.usad.core.domain.model.DropdownModel
import dev.jmbishop.usad.features.vehicle.domain.enums.VehicleType


data class DashboardTopBarState(
    val vehicleList: List<DropdownModel> = emptyList(),
    val onVehicleSelected: (Long) -> Unit = {},
    val selectedVehicleName: String = "",
    val selectedVehicleId: Long = 0,
    val navigateToAddVehicle: () -> Unit = {},
    val selectedVehicleType: VehicleType = VehicleType.CAR
)