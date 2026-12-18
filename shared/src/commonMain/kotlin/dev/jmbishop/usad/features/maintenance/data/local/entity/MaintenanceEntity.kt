package dev.jmbishop.usad.features.maintenance.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import dev.jmbishop.usad.features.vehicle.data.local.entity.VehicleEntity
import kotlin.time.Instant

@Entity(
    tableName = "maintenance",
    foreignKeys = [
        ForeignKey(
            entity = VehicleEntity::class,
            parentColumns = ["id"],
            childColumns = ["vehicle_id"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [
        Index(value = ["vehicle_id"])
    ]
)
data class MaintenanceEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    @ColumnInfo(name = "vehicle_id")
    val vehicleId: Long,

    val name: String,

    val description: String? = null,

    @ColumnInfo(name = "starting_odometer_in_meters")
    val startingOdometerInMeters: Long,

    // Distance between maintenance services, stored in meters.
    @ColumnInfo(name = "interval_in_meters")
    val intervalInMeters: Long,

    @ColumnInfo(name = "is_notification_enabled")
    val isNotificationEnabled: Boolean = true,

    @ColumnInfo(name = "is_active")
    val isActive: Boolean = true,

    @ColumnInfo(name = "created_at")
    val createdAt: Instant,

    @ColumnInfo(name = "updated_at")
    val updatedAt: Instant
)