package dev.jmbishop.usad.features.vehicle.data.local.converter

import androidx.room.TypeConverter
import dev.jmbishop.usad.features.vehicle.domain.enums.OdometerUpdateReason

class OdometerUpdateReasonConverter {

    @TypeConverter
    fun fromOdometerUpdateReason(reason: OdometerUpdateReason): String {
        return reason.name
    }

    @TypeConverter
    fun toOdometerUpdateReason(value: String): OdometerUpdateReason {
        return OdometerUpdateReason.valueOf(value)
    }
}