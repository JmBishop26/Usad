package dev.jmbishop.usad.features.maintenance.data.repository_impl

import dev.jmbishop.usad.features.maintenance.data.local.dao.MaintenanceRecordDao
import dev.jmbishop.usad.features.maintenance.data.mapper.toEntity
import dev.jmbishop.usad.features.maintenance.domain.model.MaintenanceRecordModel
import dev.jmbishop.usad.features.maintenance.domain.repository.MaintenanceRecordRepository

class MaintenanceRecordRepositoryImpl(
    private val maintenanceRecordDao: MaintenanceRecordDao
) : MaintenanceRecordRepository {
    override suspend fun addMaintenanceRecord(maintenanceRecord: MaintenanceRecordModel): Long {
        return maintenanceRecordDao.insertMaintenanceRecord(maintenanceRecord.toEntity())
    }
}