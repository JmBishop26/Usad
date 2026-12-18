package dev.jmbishop.usad.features.maintenance.domain.repository

import dev.jmbishop.usad.features.maintenance.domain.model.MaintenanceRecordModel

interface MaintenanceRecordRepository {
    suspend fun addMaintenanceRecord(
        maintenanceRecord: MaintenanceRecordModel
    ): Long
}