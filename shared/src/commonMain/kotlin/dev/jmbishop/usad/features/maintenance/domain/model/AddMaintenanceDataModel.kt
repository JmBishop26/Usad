package dev.jmbishop.usad.features.maintenance.domain.model

import dev.jmbishop.usad.features.maintenance.ui.state.MaintenanceItemUIState
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit

data class AddMaintenanceDataModel(
    val preferredDistanceUnit: DistanceUnit = DistanceUnit.KM,
    val addMaintenanceItemUIStateList: List<MaintenanceItemUIState> = listOf(MaintenanceItemUIState())
)
