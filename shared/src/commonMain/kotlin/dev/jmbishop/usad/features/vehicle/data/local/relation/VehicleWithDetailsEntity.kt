package dev.jmbishop.usad.features.vehicle.data.local.relation

import androidx.room.Embedded
import androidx.room.Relation
import dev.jmbishop.usad.features.maintenance.data.local.entity.MaintenanceEntity
import dev.jmbishop.usad.features.maintenance.data.local.entity.MaintenanceWithRecordsEntity
import dev.jmbishop.usad.features.trip.data.local.entity.TripEntity
import dev.jmbishop.usad.features.vehicle.data.local.entity.VehicleEntity

data class VehicleWithDetailsEntity(
    @Embedded
    val vehicle: VehicleEntity,

    @Relation(
        parentColumn = "id",
        entityColumn = "vehicle_id"
    )
    val trips: List<TripEntity>,

    @Relation(
        entity = MaintenanceEntity::class,
        parentColumn = "id",
        entityColumn = "vehicle_id"
    )
    val maintenanceList: List<MaintenanceWithRecordsEntity>
)