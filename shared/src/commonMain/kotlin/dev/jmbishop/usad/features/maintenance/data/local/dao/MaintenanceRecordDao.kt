package dev.jmbishop.usad.features.maintenance.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import dev.jmbishop.usad.features.maintenance.data.local.entity.MaintenanceRecordEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MaintenanceRecordDao {

    @Insert
    suspend fun insertMaintenanceRecord(
        maintenanceRecord: MaintenanceRecordEntity
    ): Long

    @Query(
        """
        SELECT * FROM maintenance_record
        WHERE maintenance_id = :maintenanceId
        ORDER BY performed_at DESC
        """
    )
    fun observeMaintenanceRecords(
        maintenanceId: Long
    ): Flow<List<MaintenanceRecordEntity>>
}