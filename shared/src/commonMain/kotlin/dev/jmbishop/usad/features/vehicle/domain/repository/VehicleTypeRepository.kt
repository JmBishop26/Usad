package dev.jmbishop.usad.features.vehicle.domain.repository

import dev.jmbishop.usad.features.vehicle.domain.model.VehicleTypeModel
import kotlinx.coroutines.flow.Flow

interface VehicleTypeRepository {
    suspend fun getVehicleTypes(): Flow<List<VehicleTypeModel>>
}