package dev.jmbishop.usad.features.maintenance.domain.model

import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit

data class MaintenanceDataModel(
    val maintenanceList: List<MaintenanceItemModel>,
    val preferredDistanceUnit: DistanceUnit
)