package dev.jmbishop.usad.features.vehicle.data.local.converter

import androidx.room.TypeConverter
import dev.jmbishop.usad.features.vehicle.domain.enums.VehicleType

class VehicleTypeConverter {
    @TypeConverter
    fun fromVehicleType(value: VehicleType): String {
        return value.name
    }

    @TypeConverter
    fun toVehicleType(value: String): VehicleType {
        return VehicleType.valueOf(value)
    }
}