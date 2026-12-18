package dev.jmbishop.usad.features.vehicle.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import dev.jmbishop.usad.features.vehicle.data.local.entity.OdometerHistoryEntity

@Dao
interface OdometerHistoryDao {

    @Insert
    suspend fun insertOdometerHistory(odometerHistoryEntity: OdometerHistoryEntity): Long
}