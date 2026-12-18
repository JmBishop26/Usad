package dev.jmbishop.usad.features.vehicle.data.local.converter

import androidx.room.TypeConverter
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit

class OdometerUnitConverter {

    @TypeConverter
    fun fromOdometerUnit(value: DistanceUnit): String {
        return value.name
    }

    @TypeConverter
    fun toOdometerUnit(value: String): DistanceUnit {
        return DistanceUnit.valueOf(value)
    }
}