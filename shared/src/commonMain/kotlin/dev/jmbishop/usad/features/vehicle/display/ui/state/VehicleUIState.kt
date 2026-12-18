package dev.jmbishop.usad.features.vehicle.display.ui.state

import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit
import dev.jmbishop.usad.features.vehicle.domain.model.VehicleModel

sealed interface VehicleUIState {

    data object Loading : VehicleUIState

    data class Success(
        val vehicleModelList: List<VehicleModel>,
        val preferredDistanceUnit: DistanceUnit
    ) : VehicleUIState

    data class Error(
        val message: String
    ) : VehicleUIState
}
