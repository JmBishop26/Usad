package dev.jmbishop.usad.features.maintenance.domain.model

data class MaintenanceWithRecordsModel(
    val maintenance: MaintenanceModel,
    val records: List<MaintenanceRecordModel>
)