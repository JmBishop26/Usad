package dev.jmbishop.usad.features.dashboard.ui.state

import dev.jmbishop.usad.core.domain.model.DropdownModel
import dev.jmbishop.usad.features.dashboard.domain.model.DashboardDataModel
import dev.jmbishop.usad.features.vehicle.domain.enums.VehicleType


sealed interface DashboardUIState {
    data object Loading : DashboardUIState
    data class Success(
        val vehicleDropdown: List<DropdownModel> = emptyList(),
        val selectedVehicleName: String,
        val selectedVehicleId: Long,
        val selectedVehicleType: VehicleType,
        val dashboardDataModel: DashboardDataModel
    ) : DashboardUIState

    data class Error(
        val isError: Boolean = true,
        val message: String,
    ) : DashboardUIState
}