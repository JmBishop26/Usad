package dev.jmbishop.usad.features.vehicle.adjust_odometer.ui.state

import dev.jmbishop.usad.core.ui.state.FormSaveState

data class AdjustOdometerUIState(
    val data: AdjustOdometerData = AdjustOdometerData.Loading,
    val formSaveState: FormSaveState = FormSaveState.Idle,

    val odometerReading: String = "",
    val odometerReadingError: String? = null,

    val error: String? = null
) {
    val isAdjustOdometerStateValid: Boolean
        get() = odometerReading.trim().isNotBlank() && odometerReadingError == null
}
