package dev.jmbishop.usad.features.trip.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import dev.jmbishop.usad.features.trip.data.local.entity.TripEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TripDao {

    @Insert
    suspend fun insertTrip(tripEntity: TripEntity): Long

    @Insert
    suspend fun insertTripList(tripEntityList: List<TripEntity>): List<Long>

    @Query(
        """
        SELECT * from trip
        WHERE vehicle_id = :vehicleId
        ORDER BY created_at DESC, id DESC
    """
    )
    fun observeTripList(vehicleId: Long): Flow<List<TripEntity>>

}