package dev.jmbishop.usad.features.vehicle.data.repository_impl


import dev.jmbishop.usad.features.maintenance.domain.model.MaintenanceModel
import dev.jmbishop.usad.features.vehicle.data.local.dao.VehicleDao
import dev.jmbishop.usad.features.vehicle.data.local.entity.VehicleEntity
import dev.jmbishop.usad.features.vehicle.data.local.relation.VehicleWithDetailsEntity
import dev.jmbishop.usad.features.vehicle.data.local.transaction.VehicleTransaction
import dev.jmbishop.usad.features.vehicle.data.mapper.toEntity
import dev.jmbishop.usad.features.vehicle.data.mapper.toModel
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit
import dev.jmbishop.usad.features.vehicle.domain.model.VehicleModel
import dev.jmbishop.usad.features.vehicle.domain.model.VehicleWithDetailsModel
import dev.jmbishop.usad.features.vehicle.domain.repository.VehicleRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class VehicleRepositoryImpl(
    private val vehicleDao: VehicleDao,
    private val vehicleTransaction: VehicleTransaction
) : VehicleRepository {

    override suspend fun insertVehicle(
        vehicleModel: VehicleModel,
        maintenanceModelList: List<MaintenanceModel>,
        preferredUnit: DistanceUnit
    ) {
        vehicleTransaction.saveVehicleANdMaintenanceAndSetActive(
            vehicleModel.toEntity(), maintenanceModelList, preferredUnit
        )
    }


    override suspend fun getVehicleById(installationId: String, vehicleId: Long): VehicleModel? {
        return vehicleDao.getVehicleById(installationId, vehicleId)?.toModel()
    }

    override suspend fun existsByName(
        installationId: String,
        vehicleName: String
    ): Boolean {
        return vehicleDao.existsByName(installationId, vehicleName)
    }

    override suspend fun getVehicles(installationId: String): List<VehicleEntity> {
        return vehicleDao.getVehicles(installationId)
    }

    override fun observeVehicles(installationId: String): Flow<List<VehicleModel>> {
        return vehicleDao.observeVehicles(installationId).map { entity ->
            entity.map { it.toModel() }
        }
    }

    override suspend fun getFirstVehicle(installationId: String): VehicleEntity? {
        return vehicleDao.getFirstVehicle(installationId)
    }

    override suspend fun getDetailedVehicleById(
        installationId: String,
        vehicleId: Long
    ): VehicleWithDetailsEntity? {
        return vehicleDao.getDetailedVehicle(installationId, vehicleId)
    }

    override fun observeDetailedVehicleById(
        installationId: String,
        vehicleId: Long
    ): Flow<VehicleWithDetailsModel?> {
        return vehicleDao.observeDetailedVehicleById(installationId, vehicleId).map { entity ->
            entity?.toModel()
        }
    }

    override fun observeVehicleById(
        installationId: String,
        vehicleId: Long
    ): Flow<VehicleModel?> {
        return vehicleDao.observeVehicleById(installationId, vehicleId).map {
            it?.toModel()
        }
    }


}