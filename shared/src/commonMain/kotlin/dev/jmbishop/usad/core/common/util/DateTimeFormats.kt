package dev.jmbishop.usad.core.common.util

import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.format.DateTimeFormatBuilder
import kotlinx.datetime.format.MonthNames
import kotlinx.datetime.format.char

object DateTimeFormats {

    private fun DateTimeFormatBuilder.WithDateTime.date(
        monthNames: MonthNames,
        abbreviated: Boolean = false
    ) {
        monthName(monthNames)

        if (abbreviated) {
            chars(". ")
        } else {
            char(' ')
        }

        day()
        chars(", ")
        year()
    }

    private fun DateTimeFormatBuilder.WithDateTime.time12Hour() {
        amPmHour()
        char(':')
        minute()
        char(' ')
        amPmMarker("AM", "PM")
    }

    private fun DateTimeFormatBuilder.WithDateTime.time24Hour() {
        hour()
        char(':')
        minute()
    }

    // October 24, 2026
    val FULL_DATE = LocalDateTime.Format {
        date(MonthNames.ENGLISH_FULL)
    }

    // Oct. 24, 2026
    val SHORT_DATE = LocalDateTime.Format {
        date(MonthNames.ENGLISH_ABBREVIATED, abbreviated = true)
    }

    // 08:27PM
    val TIME_12_HOUR = LocalDateTime.Format {
        time12Hour()
    }

    // 20:27
    val TIME_24_HOUR = LocalDateTime.Format {
        time24Hour()
    }

    // October 24, 2026 08:27PM
    val FULL_DATE_TIME = LocalDateTime.Format {
        date(MonthNames.ENGLISH_FULL)
        char(' ')
        time12Hour()
    }

    // Oct. 24, 2026 08:27PM
    val SHORT_DATE_TIME = LocalDateTime.Format {
        date(MonthNames.ENGLISH_ABBREVIATED, abbreviated = true)
        char(' ')
        time12Hour()
    }
}