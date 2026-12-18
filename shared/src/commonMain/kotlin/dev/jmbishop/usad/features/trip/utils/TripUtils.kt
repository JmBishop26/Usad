package dev.jmbishop.usad.features.trip.utils

import dev.jmbishop.usad.core.common.util.DateTimeFormats
import dev.jmbishop.usad.core.common.util.toDisplayDuration
import dev.jmbishop.usad.core.common.util.toOneDecimalPlace
import dev.jmbishop.usad.core.common.util.toTitleCase
import dev.jmbishop.usad.features.trip.domain.enums.TripStatus
import dev.jmbishop.usad.features.trip.domain.enums.TripTrackingType
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit.KM
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit.MI
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.math.roundToInt
import kotlin.time.Instant

fun formatTripDateTime(
    startedAt: Instant,
    endedAt: Instant?,
    tripTrackingType: TripTrackingType
): String {
    val timeZone = TimeZone.currentSystemDefault()

    val startDateTime = startedAt.toLocalDateTime(timeZone)
    val endDateTime = endedAt?.toLocalDateTime(timeZone)

    val date = DateTimeFormats.SHORT_DATE.format(startDateTime)
    val startTime = DateTimeFormats.TIME_12_HOUR.format(startDateTime)

    val endTime = endDateTime?.let {
        DateTimeFormats.TIME_12_HOUR.format(it)
    } ?: "In progress"

    return when (tripTrackingType) {
        TripTrackingType.GPS -> "$date • $startTime – $endTime"
        TripTrackingType.MANUAL -> date
    }
}


fun Double.formatAverageSpeed(
    preferredDistanceUnit: DistanceUnit,
    tripTrackingType: TripTrackingType
): String {
    val speed = when (preferredDistanceUnit) {
        KM -> this * 3.6
        MI -> this * 2.23694
    }

    val unit = preferredDistanceUnit.speedUnit

    val displayValue = when (tripTrackingType) {
        TripTrackingType.GPS -> "${speed.roundToInt()} $unit"
        else -> "N/A"
    }


    return displayValue
}

fun formatDuration(
    startedAt: Instant,
    endedAt: Instant?,
    tripStatus: TripStatus,
    tripTrackingType: TripTrackingType
): String {
    return when (tripTrackingType) {
        TripTrackingType.GPS -> {
            if (endedAt == null) return tripStatus.name.toTitleCase()

            val duration = endedAt - startedAt

            if (duration.isNegative()) return "Invalid duration"

            duration.toDisplayDuration()
        }

        TripTrackingType.MANUAL -> "N/A"
    }
}

fun Double.toFormattedSpeed(unit: DistanceUnit): String {
    return "${toOneDecimalPlace()} ${unit.speedUnit}"
}