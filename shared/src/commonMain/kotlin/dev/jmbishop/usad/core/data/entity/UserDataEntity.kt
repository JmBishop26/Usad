package dev.jmbishop.usad.core.data.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit

@Entity(tableName = "user_data")
data class UserDataEntity(
    @PrimaryKey
    val id: Long = 1,
    @ColumnInfo(name = "installation_id")
    val installationId: String,
    @ColumnInfo(name = "active_vehicle_id")
    val activeVehicleId: Long? = null,
    @ColumnInfo(name = "preferred_distance_unit")
    val preferredDistanceUnit: DistanceUnit = DistanceUnit.KM
)
