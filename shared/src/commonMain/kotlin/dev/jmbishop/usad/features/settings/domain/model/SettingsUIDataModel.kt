package dev.jmbishop.usad.features.settings.domain.model

import dev.jmbishop.usad.core.ui.ThemeMode
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit

data class SettingsUIDataModel(
    val preferredDistanceUnit: DistanceUnit,
    val globalMaintenanceNotificationEnabled: Boolean,
    val themeMode: ThemeMode,
)
