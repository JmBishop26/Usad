package dev.jmbishop.usad.features.vehicle.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import dev.jmbishop.usad.features.vehicle.domain.enums.VehicleType
import kotlin.time.Instant

@Entity(
    tableName = "vehicle",
    foreignKeys = [
        ForeignKey(
            entity = VehicleTypeEntity::class,
            parentColumns = ["id"],
            childColumns = ["vehicle_type_id"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [
        Index(value = ["vehicle_type_id"])
    ]
)
data class VehicleEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    @ColumnInfo(name = "installation_id")
    val installationId: String,

    @ColumnInfo(name = "vehicle_name")
    val vehicleName: String,

    @ColumnInfo(name = "vehicle_type_id")
    val vehicleTypeId: Long,

    @ColumnInfo(name = "vehicle_type")
    val vehicleType: VehicleType,

    @ColumnInfo(name = "vehicle_brand")
    val vehicleBrand: String? = null,

    @ColumnInfo(name = "vehicle_model")
    val vehicleModel: String? = null,

    @ColumnInfo(name = "odometer_in_meter")
    val odometerInMeter: Long,

    @ColumnInfo(name = "is_active")
    val isActive: Boolean = true,

    @ColumnInfo(name = "created_at")
    val createdAt: Instant,

    @ColumnInfo(name = "updated_at")
    val updatedAt: Instant
)
