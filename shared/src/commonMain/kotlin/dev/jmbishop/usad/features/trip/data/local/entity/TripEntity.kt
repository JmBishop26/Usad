package dev.jmbishop.usad.features.trip.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import dev.jmbishop.usad.features.trip.domain.enums.TripStatus
import dev.jmbishop.usad.features.trip.domain.enums.TripTrackingType
import dev.jmbishop.usad.features.vehicle.data.local.entity.VehicleEntity
import kotlin.time.Instant

@Entity(
    tableName = "trip",
    foreignKeys = [
        ForeignKey(
            entity = VehicleEntity::class,
            parentColumns = ["id"],
            childColumns = ["vehicle_id"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [
        Index(value = ["vehicle_id"]),
        Index(value = ["started_at"])
    ]
)
data class TripEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    @ColumnInfo(name = "vehicle_id")
    val vehicleId: Long,

    // Always stored in meters.
    @ColumnInfo(name = "distance_in_meters")
    val distanceInMeters: Long = 0,

    @ColumnInfo(name = "average_speed_mps")
    val averageSpeedMps: Double = 0.0,

    @ColumnInfo(name = "tracking_type")
    val trackingType: TripTrackingType,

    @ColumnInfo(name = "started_at")
    val startedAt: Instant,

    @ColumnInfo(name = "ended_at")
    val endedAt: Instant? = null,

    val status: TripStatus = TripStatus.IN_PROGRESS,

    @ColumnInfo(name = "created_at")
    val createdAt: Instant
)
