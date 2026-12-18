package dev.jmbishop.usad.features.trip.summary.ui.state

import dev.jmbishop.usad.core.ui.state.FormSaveState

data class GpsTripSummaryUIState(
    val vehicleName: String = "Current Vehicle",
    val formSaveState: FormSaveState = FormSaveState.Idle,
)
