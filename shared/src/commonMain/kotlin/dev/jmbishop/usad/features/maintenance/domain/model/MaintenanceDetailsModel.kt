package dev.jmbishop.usad.features.maintenance.domain.model

import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit

data class MaintenanceDetailsModel(
    val maintenanceWithRecordsModel: MaintenanceWithRecordsModel,
    val maintenanceItemModel: MaintenanceItemModel,
    val preferredDistanceUnit: DistanceUnit,
    val currentOdometer: Long,
)
