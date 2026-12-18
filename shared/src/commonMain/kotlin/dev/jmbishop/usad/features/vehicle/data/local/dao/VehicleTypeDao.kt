package dev.jmbishop.usad.features.vehicle.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import dev.jmbishop.usad.features.vehicle.data.local.entity.VehicleTypeEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface VehicleTypeDao {

    @Query("SELECT * FROM vehicle_type ORDER BY type ASC")
    fun observeVehicleTypes(): Flow<List<VehicleTypeEntity>>

    @Insert
    suspend fun insertAll(vehicleTypes: List<VehicleTypeEntity>)

    @Query("SELECT COUNT(*) FROM vehicle_type")
    suspend fun count(): Int
}