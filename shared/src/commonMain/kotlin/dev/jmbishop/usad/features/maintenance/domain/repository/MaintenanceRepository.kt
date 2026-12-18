package dev.jmbishop.usad.features.maintenance.domain.repository

import dev.jmbishop.usad.features.maintenance.domain.model.MaintenanceModel
import dev.jmbishop.usad.features.maintenance.domain.model.MaintenanceWithRecordsModel
import kotlinx.coroutines.flow.Flow

interface MaintenanceRepository {
    fun observeMaintenanceList(vehicleId: Long): Flow<List<MaintenanceModel>>

    fun observeMaintenanceWithRecordsList(vehicleId: Long): Flow<List<MaintenanceWithRecordsModel>>

    fun observeMaintenanceWithRecords(
        maintenanceId: Long,
        vehicleId: Long,
    ): Flow<MaintenanceWithRecordsModel?>

    suspend fun deactivateMaintenance(
        maintenanceId: Long,
        vehicleId: Long
    ): Int
}