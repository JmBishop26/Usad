package dev.jmbishop.usad.features.maintenance.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import kotlin.time.Instant

@Entity(
    tableName = "maintenance_record",
    foreignKeys = [
        ForeignKey(
            entity = MaintenanceEntity::class,
            parentColumns = ["id"],
            childColumns = ["maintenance_id"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [
        Index(value = ["maintenance_id"]),
        Index(value = ["performed_at"])
    ]
)
data class MaintenanceRecordEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    @ColumnInfo(name = "maintenance_id")
    val maintenanceId: Long,

    @ColumnInfo(name = "performed_at")
    val performedAt: Instant,

    @ColumnInfo(name = "odometer_in_meters")
    val odometerInMeters: Long,

    val cost: Long? = null,

    val notes: String? = null,

    @ColumnInfo(name = "created_at")
    val createdAt: Instant
)