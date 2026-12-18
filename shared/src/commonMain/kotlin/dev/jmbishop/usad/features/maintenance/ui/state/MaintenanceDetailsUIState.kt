package dev.jmbishop.usad.features.maintenance.ui.state

import dev.jmbishop.usad.features.maintenance.domain.model.MaintenanceItemModel
import dev.jmbishop.usad.features.maintenance.domain.model.MaintenanceWithRecordsModel
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit

interface MaintenanceDetailsUIState {
    data object Loading : MaintenanceDetailsUIState

    data class Success(
        val maintenanceWithRecordModel: MaintenanceWithRecordsModel,
        val maintenanceItemModel: MaintenanceItemModel,
        val preferredDistanceUnit: DistanceUnit,
        val currentOdometer: Long
    ) : MaintenanceDetailsUIState

    data class Error(
        val message: String
    ) : MaintenanceDetailsUIState
}