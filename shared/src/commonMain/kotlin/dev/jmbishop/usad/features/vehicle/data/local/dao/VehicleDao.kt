package dev.jmbishop.usad.features.vehicle.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import dev.jmbishop.usad.features.vehicle.data.local.entity.VehicleEntity
import dev.jmbishop.usad.features.vehicle.data.local.relation.VehicleWithDetailsEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface VehicleDao {

    @Insert
    suspend fun insertVehicle(vehicleEntity: VehicleEntity): Long

    @Query(
        """
        SELECT EXISTS(
            SELECT 1
            FROM vehicle
            WHERE installation_id = :installationId
            AND LOWER(TRIM(vehicle_name)) = LOWER(TRIM(:vehicleName))
        )
    """
    )
    suspend fun existsByName(
        installationId: String,
        vehicleName: String
    ): Boolean

    @Query(
        """
        SELECT * FROM vehicle
        WHERE installation_id = :installationId AND id = :vehicleId
        ORDER BY id ASC
    """
    )
    suspend fun getVehicleById(installationId: String, vehicleId: Long): VehicleEntity?

    @Query(
        """
        SELECT * FROM vehicle
        WHERE installation_id = :installationId
        ORDER BY id ASC
    """
    )
    suspend fun getVehicles(
        installationId: String
    ): List<VehicleEntity>

    @Query(
        """
        SELECT * FROM vehicle
        WHERE installation_id = :installationId
        ORDER BY id ASC
    """
    )
    fun observeVehicles(
        installationId: String
    ): Flow<List<VehicleEntity>>

    @Query(
        """
        SELECT * FROM vehicle
        WHERE installation_id = :installationId
        ORDER BY id ASC
        LIMIT 1
    """
    )
    suspend fun getFirstVehicle(
        installationId: String
    ): VehicleEntity?

    @Transaction
    @Query(
        """
        SELECT * FROM vehicle
        WHERE installation_id = :installationId AND id = :vehicleId
        ORDER BY id ASC
    """
    )
    suspend fun getDetailedVehicle(
        installationId: String,
        vehicleId: Long
    ): VehicleWithDetailsEntity?

    @Transaction
    @Query(
        """
        SELECT * FROM vehicle
        WHERE installation_id = :installationId
          AND id = :vehicleId
    """
    )
    fun observeDetailedVehicleById(
        installationId: String,
        vehicleId: Long
    ): Flow<VehicleWithDetailsEntity?>

    @Transaction
    @Query(
        """
        SELECT * FROM vehicle
        WHERE installation_id = :installationId
          AND id = :vehicleId
    """
    )
    fun observeVehicleById(
        installationId: String,
        vehicleId: Long
    ): Flow<VehicleEntity?>


    @Query(
        value = """
        UPDATE vehicle
        SET odometer_in_meter = odometer_in_meter + :newOdometer
        WHERE id = :vehicleId
    """
    )
    suspend fun incrementOdometerById(vehicleId: Long, newOdometer: Long)

    @Query(
        """
        UPDATE vehicle
        SET odometer_in_meter = :newOdometer
        WHERE installation_id = :installationId AND id = :vehicleId
    """
    )
    suspend fun updateCurrentOdometerById(
        installationId: String,
        vehicleId: Long,
        newOdometer: Long
    )
}