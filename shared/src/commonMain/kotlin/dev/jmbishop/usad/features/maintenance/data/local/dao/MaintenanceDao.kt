package dev.jmbishop.usad.features.maintenance.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import dev.jmbishop.usad.features.maintenance.data.local.entity.MaintenanceEntity
import dev.jmbishop.usad.features.maintenance.data.local.entity.MaintenanceWithRecordsEntity
import kotlinx.coroutines.flow.Flow
import kotlin.time.Instant

@Dao
interface MaintenanceDao {

    @Insert
    suspend fun insertMaintenance(maintenance: MaintenanceEntity): Long

    @Insert
    suspend fun insertMaintenanceList(maintenanceList: List<MaintenanceEntity>)

    @Query(
        """
        SELECT * from maintenance
        WHERE vehicle_id = :vehicleId
        AND is_active = 1
    """
    )
    fun observeMaintenanceList(vehicleId: Long): Flow<List<MaintenanceEntity>>

    @Transaction
    @Query(
        """
        SELECT * FROM maintenance
        WHERE vehicle_id = :vehicleId
        AND is_active = 1
        """
    )
    fun observeMaintenanceWithRecordsList(vehicleId: Long): Flow<List<MaintenanceWithRecordsEntity>>


    @Transaction
    @Query(
        """
        SELECT * FROM maintenance
        WHERE id = :maintenanceId AND vehicle_id = :vehicleId
        AND is_active = 1
        LIMIT 1
    """
    )
    fun observeMaintenanceWithRecords(
        maintenanceId: Long,
        vehicleId: Long
    ): Flow<MaintenanceWithRecordsEntity?>

    @Query(
        """
        UPDATE maintenance
        SET is_active = 0, updated_at = :updatedAt
        WHERE id = :maintenanceId AND vehicle_id = :vehicleId
        """
    )
    suspend fun deactivateMaintenance(
        maintenanceId: Long,
        vehicleId: Long,
        updatedAt: Instant
    ): Int
}