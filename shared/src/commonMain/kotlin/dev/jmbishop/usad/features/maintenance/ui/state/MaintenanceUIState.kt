package dev.jmbishop.usad.features.maintenance.ui.state

import dev.jmbishop.usad.features.maintenance.domain.model.MaintenanceItemModel
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit

sealed interface MaintenanceUIState {
    data object Loading : MaintenanceUIState

    data class Success(
        val allMaintenanceItemList: List<MaintenanceItemModel>,
        val upcomingMaintenanceItemList: List<MaintenanceItemModel>,
        val overdueMaintenanceItemList: List<MaintenanceItemModel>,
        val preferredDistanceUnit: DistanceUnit
    ) : MaintenanceUIState

    data class Error(
        val message: String
    ) : MaintenanceUIState
}
