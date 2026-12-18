package dev.jmbishop.usad.features.maintenance.ui.state

import dev.jmbishop.usad.core.ui.state.FormSaveState
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit

data class AddMaintenanceUIState(
    val preferredDistanceUnit: DistanceUnit = DistanceUnit.KM,

    val maintenanceItemList: List<MaintenanceItemUIState> = listOf(MaintenanceItemUIState()),

    val formSaveState: FormSaveState = FormSaveState.Idle
) {
    val isFormValid: Boolean
        get() = maintenanceItemList.all {
            it.name.isNotBlank() &&
                    it.nameError == null &&
                    it.intervalError == null
        }
}