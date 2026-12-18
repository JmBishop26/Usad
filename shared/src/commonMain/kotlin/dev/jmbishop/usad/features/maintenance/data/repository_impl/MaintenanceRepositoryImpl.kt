package dev.jmbishop.usad.features.maintenance.data.repository_impl

import dev.jmbishop.usad.features.maintenance.data.local.dao.MaintenanceDao
import dev.jmbishop.usad.features.maintenance.data.mapper.toModel
import dev.jmbishop.usad.features.maintenance.domain.model.MaintenanceModel
import dev.jmbishop.usad.features.maintenance.domain.model.MaintenanceWithRecordsModel
import dev.jmbishop.usad.features.maintenance.domain.repository.MaintenanceRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlin.time.Clock

class MaintenanceRepositoryImpl(
    private val maintenanceDao: MaintenanceDao
) : MaintenanceRepository {

    override fun observeMaintenanceList(vehicleId: Long): Flow<List<MaintenanceModel>> {
        return maintenanceDao.observeMaintenanceList(vehicleId).map { entity ->
            entity.map { it.toModel() }
        }
    }

    override fun observeMaintenanceWithRecordsList(vehicleId: Long): Flow<List<MaintenanceWithRecordsModel>> {
        return maintenanceDao.observeMaintenanceWithRecordsList(vehicleId).map { entities ->
            entities.map { it.toModel() }
        }
    }

    override fun observeMaintenanceWithRecords(
        maintenanceId: Long,
        vehicleId: Long
    ): Flow<MaintenanceWithRecordsModel?> {
        return maintenanceDao.observeMaintenanceWithRecords(
            maintenanceId = maintenanceId, vehicleId = vehicleId
        ).map { entity ->
            entity?.toModel()
        }
    }

    override suspend fun deactivateMaintenance(
        maintenanceId: Long,
        vehicleId: Long
    ): Int {
        return maintenanceDao.deactivateMaintenance(
            maintenanceId = maintenanceId,
            vehicleId = vehicleId,
            updatedAt = Clock.System.now()
        )
    }


}