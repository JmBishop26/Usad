package dev.jmbishop.usad.features.maintenance.ui.util

import dev.jmbishop.usad.core.common.util.validateString
import dev.jmbishop.usad.core.common.util.validateStringToLongValues
import dev.jmbishop.usad.features.maintenance.ui.state.MaintenanceItemUIState

fun List<MaintenanceItemUIState>.updateMaintenanceName(
    id: String,
    value: String
): List<MaintenanceItemUIState> {
    return map { item ->
        if (item.id == id) {
            item.copy(
                name = value,
                nameError = validateString(
                    value = value,
                    required = true,
                    fieldName = "Item Name"
                )
            )
        } else {
            item
        }
    }
}

fun List<MaintenanceItemUIState>.updateMaintenanceInterval(
    id: String,
    value: String
): List<MaintenanceItemUIState> {
    return map { item ->
        if (item.id == id) {
            val interval = value.trim()

            item.copy(
                interval = interval,
                intervalError = validateStringToLongValues(
                    value = interval,
                    fieldName = "Interval",
                    mustBeGreaterThanZero = true,
                )
            )
        } else {
            item
        }
    }
}

fun List<MaintenanceItemUIState>.addMaintenanceItem(
    maxItems: Int = 5
): List<MaintenanceItemUIState> {
    if (size >= maxItems) return this

    return this + MaintenanceItemUIState()
}

fun List<MaintenanceItemUIState>.removeMaintenanceItem(
    id: String
): List<MaintenanceItemUIState> {
    return filterNot { it.id == id }
}

fun List<MaintenanceItemUIState>.validateMaintenanceItems(): List<MaintenanceItemUIState> {
    return map { item ->
        item.copy(
            nameError = validateString(
                value = item.name,
                required = true,
                fieldName = "Item Name"
            ),
            intervalError = validateStringToLongValues(
                value = item.interval,
                fieldName = "Interval",
                mustBeGreaterThanZero = true
            )
        )
    }
}