package dev.jmbishop.usad.features.vehicle.domain.repository

import dev.jmbishop.usad.features.maintenance.domain.model.MaintenanceModel
import dev.jmbishop.usad.features.vehicle.data.local.entity.VehicleEntity
import dev.jmbishop.usad.features.vehicle.data.local.relation.VehicleWithDetailsEntity
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit
import dev.jmbishop.usad.features.vehicle.domain.model.VehicleModel
import dev.jmbishop.usad.features.vehicle.domain.model.VehicleWithDetailsModel
import kotlinx.coroutines.flow.Flow


interface VehicleRepository {

    suspend fun insertVehicle(
        vehicleModel: VehicleModel,
        maintenanceModelList: List<MaintenanceModel>,
        preferredUnit: DistanceUnit
    )

    suspend fun getVehicleById(installationId: String, vehicleId: Long): VehicleModel?

    suspend fun existsByName(installationId: String, vehicleName: String): Boolean

    suspend fun getVehicles(installationId: String): List<VehicleEntity>

    fun observeVehicles(installationId: String): Flow<List<VehicleModel>>

    suspend fun getFirstVehicle(installationId: String): VehicleEntity?

    suspend fun getDetailedVehicleById(
        installationId: String,
        vehicleId: Long
    ): VehicleWithDetailsEntity?

    fun observeDetailedVehicleById(
        installationId: String,
        vehicleId: Long
    ): Flow<VehicleWithDetailsModel?>

    fun observeVehicleById(
        installationId: String,
        vehicleId: Long
    ): Flow<VehicleModel?>
}