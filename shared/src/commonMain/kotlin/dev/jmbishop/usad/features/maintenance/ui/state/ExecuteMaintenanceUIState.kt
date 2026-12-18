package dev.jmbishop.usad.features.maintenance.ui.state

import dev.jmbishop.usad.core.ui.state.FormSaveState
import dev.jmbishop.usad.features.maintenance.domain.model.MaintenanceItemModel
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit

data class ExecuteMaintenanceUIState(
    val isSheetVisible: Boolean = false,
    val selectedMaintenance: MaintenanceItemModel? = null,
    val odometerReading: String = "",
    val odometerReadingError: String? = null,
    val currentOdometer: Long = 0L,
    val preferredDistanceUnit: DistanceUnit = DistanceUnit.KM,
    val formSaveState: FormSaveState = FormSaveState.Idle
)
