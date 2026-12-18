package dev.jmbishop.usad.core.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import dev.jmbishop.usad.core.data.entity.UserDataEntity
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDataDao {

    @Query("SELECT * FROM user_data WHERE id = 1")
    suspend fun getUserData(): UserDataEntity?

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(userData: UserDataEntity)

    @Update
    suspend fun update(userData: UserDataEntity)

    @Query("DELETE FROM user_data")
    suspend fun deleteUserData()

    @Query(
        """
        UPDATE user_data
        SET active_vehicle_id = :vehicleId, preferred_distance_unit = :preferredUnit
        WHERE id = 1
    """
    )
    suspend fun updateActiveVehicleAndPreferredDistanceUnit(
        vehicleId: Long?,
        preferredUnit: DistanceUnit
    )

    @Query(
        """
                UPDATE user_data
        SET active_vehicle_id = :vehicleId
        WHERE id = 1
    """
    )
    suspend fun updateVehicleId(vehicleId: Long)

    @Query("SELECT * FROM user_data WHERE id = 1")
    fun observeUserData(): Flow<UserDataEntity?>


    @Query(
        """
        UPDATE user_data
        SET preferred_distance_unit = :unit
        WHERE id = 1
    """
    )
    suspend fun updatePreferredDistanceUnit(unit: DistanceUnit)
}