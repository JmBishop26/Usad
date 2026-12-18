package dev.jmbishop.usad.core.common.util

import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.format
import kotlinx.datetime.format.DateTimeFormat
import kotlinx.datetime.toLocalDateTime
import kotlin.math.round
import kotlin.time.Duration
import kotlin.time.Instant

fun Long.unitToMeter(unit: DistanceUnit): Long {
    return when (unit) {
        DistanceUnit.KM -> this * 1_000L
        DistanceUnit.MI -> (this * 1_609.344).toLong()
    }
}

fun Long.meterToUnit(unit: DistanceUnit): Long {
    return when (unit) {
        DistanceUnit.KM -> this / 1_000L
        DistanceUnit.MI -> (this / 1_609.344).toLong()
    }
}

fun Double.meterToUnitPh(unit: DistanceUnit): Double {
    return when (unit) {
        DistanceUnit.KM -> this * 3.6
        DistanceUnit.MI -> this * 2.236936
    }
}

fun Instant.format(
    pattern: DateTimeFormat<LocalDateTime>,
    timeZone: TimeZone = TimeZone.currentSystemDefault()
): String {
    return this.toLocalDateTime(timeZone).format(pattern)
}

fun Double.toOneDecimalPlace(): String {
    return (round(this * 10) / 10).toString()
}


fun Duration.toDisplayDuration(): String {
    val hours = inWholeHours
    val minutes = inWholeMinutes % 60
    val seconds = inWholeSeconds % 60

    return when {
        hours > 0 -> "$hours hr $minutes min"
        minutes > 0 -> "$minutes min"
        else -> "${seconds.coerceAtLeast(0)} sec"
    }
}

fun Long.toFormattedNumber(): String {
    val number = this.toString()
    return number.reversed()
        .chunked(3)
        .joinToString(",")
        .reversed()
}

fun String.toFormattedNumber(): String {
    return this.reversed()
        .chunked(3)
        .joinToString(",")
        .reversed()
}


fun String.toTitleCase(): String =
    trim()
        .lowercase()
        .split(Regex("\\s+"))
        .joinToString(" ") { word ->
            word.replaceFirstChar { char ->
                char.titlecase()
            }
        }

fun Long.toFormattedDistanceWithConversion(unit: DistanceUnit): String {
    return "${meterToUnit(unit).toFormattedNumber()} ${unit.name.lowercase()}"
}

fun Long.toFormattedDistance(unit: DistanceUnit): String {
    return "${toFormattedNumber()} ${unit.name.lowercase()}"
}

fun Long.toDurationClockLabel(): String {
    val totalSeconds = (this / 1_000L).coerceAtLeast(0L)
    val hours = totalSeconds / 3_600L
    val minutes = (totalSeconds % 3_600L) / 60L
    val seconds = totalSeconds % 60L

    return "${hours.toPaddedTimePart()}:${minutes.toPaddedTimePart()}:${seconds.toPaddedTimePart()}"
}

private fun Long.toPaddedTimePart(): String {
    return toString().padStart(2, '0')
}