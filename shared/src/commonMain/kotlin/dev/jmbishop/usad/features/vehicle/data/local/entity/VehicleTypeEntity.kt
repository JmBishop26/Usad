package dev.jmbishop.usad.features.vehicle.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import dev.jmbishop.usad.features.vehicle.domain.enums.VehicleType

@Entity(tableName = "vehicle_type")
data class VehicleTypeEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val type: VehicleType,
    val name: String,
    val isActive: Boolean
)