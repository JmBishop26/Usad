package dev.jmbishop.usad.core.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import dev.jmbishop.usad.core.data.converter.InstantConverter
import dev.jmbishop.usad.core.data.dao.UserDataDao
import dev.jmbishop.usad.core.data.entity.UserDataEntity
import dev.jmbishop.usad.features.maintenance.data.local.dao.MaintenanceDao
import dev.jmbishop.usad.features.maintenance.data.local.dao.MaintenanceRecordDao
import dev.jmbishop.usad.features.maintenance.data.local.entity.MaintenanceEntity
import dev.jmbishop.usad.features.maintenance.data.local.entity.MaintenanceRecordEntity
import dev.jmbishop.usad.features.trip.data.local.dao.TripDao
import dev.jmbishop.usad.features.trip.data.local.entity.TripEntity
import dev.jmbishop.usad.features.vehicle.data.local.converter.OdometerUnitConverter
import dev.jmbishop.usad.features.vehicle.data.local.converter.OdometerUpdateReasonConverter
import dev.jmbishop.usad.features.vehicle.data.local.converter.VehicleTypeConverter
import dev.jmbishop.usad.features.vehicle.data.local.dao.OdometerHistoryDao
import dev.jmbishop.usad.features.vehicle.data.local.dao.VehicleDao
import dev.jmbishop.usad.features.vehicle.data.local.dao.VehicleTypeDao
import dev.jmbishop.usad.features.vehicle.data.local.entity.OdometerHistoryEntity
import dev.jmbishop.usad.features.vehicle.data.local.entity.VehicleEntity
import dev.jmbishop.usad.features.vehicle.data.local.entity.VehicleTypeEntity

@Database(
    entities = [
        UserDataEntity::class,
        VehicleTypeEntity::class,
        VehicleEntity::class,
        TripEntity::class,
        MaintenanceEntity::class,
        MaintenanceRecordEntity::class,
        OdometerHistoryEntity::class
    ],
    version = 1,
    exportSchema = true
)
@TypeConverters(
    VehicleTypeConverter::class,
    InstantConverter::class,
    OdometerUnitConverter::class,
    OdometerUpdateReasonConverter::class
)
abstract class UsadDatabase : RoomDatabase() {

    abstract fun userDataDao(): UserDataDao
    abstract fun vehicleTypeDao(): VehicleTypeDao
    abstract fun vehicleDao(): VehicleDao
    abstract fun tripDao(): TripDao
    abstract fun maintenanceDao(): MaintenanceDao
    abstract fun maintenanceRecordDao(): MaintenanceRecordDao

    abstract fun odometerHistoryDao(): OdometerHistoryDao
}