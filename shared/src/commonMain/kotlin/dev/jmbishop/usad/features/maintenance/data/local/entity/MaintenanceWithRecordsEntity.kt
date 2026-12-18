package dev.jmbishop.usad.features.maintenance.data.local.entity

import androidx.room.Embedded
import androidx.room.Relation

data class MaintenanceWithRecordsEntity(
    @Embedded
    val maintenance: MaintenanceEntity,

    @Relation(
        parentColumn = "id",
        entityColumn = "maintenance_id"
    )
    val records: List<MaintenanceRecordEntity>
)
