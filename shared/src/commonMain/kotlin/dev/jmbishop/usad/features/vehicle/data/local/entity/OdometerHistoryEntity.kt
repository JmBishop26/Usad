package dev.jmbishop.usad.features.vehicle.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import dev.jmbishop.usad.features.vehicle.domain.enums.OdometerUpdateReason
import kotlin.time.Instant

@Entity(
    tableName = "odometer_history",
    foreignKeys = [
        ForeignKey(
            entity = VehicleEntity::class,
            parentColumns = ["id"],
            childColumns = ["vehicle_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("vehicle_id")]
)
data class OdometerHistoryEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    @ColumnInfo(name = "vehicle_id")
    val vehicleId: Long,

    @ColumnInfo(name = "previous_odometer_in_meter")
    val previousOdometerInMeters: Long?,

    @ColumnInfo(name = "new_odometer_in_meter")
    val newOdometerInMeters: Long,

    @ColumnInfo(name = "reason")
    val reason: OdometerUpdateReason,

    @ColumnInfo(name = "created_at")
    val createdAt: Instant
)