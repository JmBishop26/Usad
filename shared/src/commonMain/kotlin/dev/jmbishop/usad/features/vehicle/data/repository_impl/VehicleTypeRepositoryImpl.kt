package dev.jmbishop.usad.features.vehicle.data.repository_impl

import dev.jmbishop.usad.features.vehicle.data.local.dao.VehicleTypeDao
import dev.jmbishop.usad.features.vehicle.data.mapper.toDomain
import dev.jmbishop.usad.features.vehicle.domain.model.VehicleTypeModel
import dev.jmbishop.usad.features.vehicle.domain.repository.VehicleTypeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class VehicleTypeRepositoryImpl(
    private val vehicleTypeDao: VehicleTypeDao
) : VehicleTypeRepository {
    override suspend fun getVehicleTypes(): Flow<List<VehicleTypeModel>> {
        return vehicleTypeDao.observeVehicleTypes()
            .map { entities ->
                entities.map { it.toDomain() }
            }
    }
}