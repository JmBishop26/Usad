package dev.jmbishop.usad.features.settings.ui.state

import dev.jmbishop.usad.core.ui.ThemeMode
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit

sealed interface SettingsUIState {
    data object Loading : SettingsUIState
    data class Success(
        val preferredDistanceUnit: DistanceUnit,
        val globalMaintenanceNotificationEnabled: Boolean,
        val notificationPermissionAllowed: Boolean,
        val notificationPermissionRequestToken: Int = 0,
        val themeMode: ThemeMode,
        val preferredDistanceUpdateState: UpdateSettingsState = UpdateSettingsState.Idle,
        val notificationUpdateState: UpdateSettingsState = UpdateSettingsState.Idle,
        val themeUpdateState: UpdateSettingsState = UpdateSettingsState.Idle,
    ) : SettingsUIState

    data class Error(
        val message: String
    ) : SettingsUIState
}

sealed interface UpdateSettingsState {
    data object Idle : UpdateSettingsState
    data object Loading : UpdateSettingsState
    data class Success(
        val message: String
    ) : UpdateSettingsState

    data class Error(
        val message: String
    ) : UpdateSettingsState
}