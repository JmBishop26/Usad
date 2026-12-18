package dev.jmbishop.usad.features.vehicle.adjust_odometer.ui.state

import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit

sealed interface AdjustOdometerData {
    data object Loading : AdjustOdometerData

    data class Error(
        val message: String
    ) : AdjustOdometerData


    data class Success(
        val preferredDistanceUnit: DistanceUnit,
        val currentOdometerReading: Long
    ) : AdjustOdometerData
}
