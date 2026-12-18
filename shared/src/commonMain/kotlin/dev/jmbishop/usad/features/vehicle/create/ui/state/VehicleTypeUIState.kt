package dev.jmbishop.usad.features.vehicle.create.ui.state

import dev.jmbishop.usad.core.domain.model.DropdownModel
import dev.jmbishop.usad.features.vehicle.domain.model.VehicleTypeModel

sealed interface VehicleTypesUIState {
    data object Loading : VehicleTypesUIState
    data class Success(
        val vehicleTypes: List<VehicleTypeModel>,
        val odometerUnitDropdown: List<DropdownModel>
    ) : VehicleTypesUIState

    data class Error(
        val message: String
    ) : VehicleTypesUIState
}