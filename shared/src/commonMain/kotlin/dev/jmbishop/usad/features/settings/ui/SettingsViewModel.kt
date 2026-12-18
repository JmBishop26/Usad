package dev.jmbishop.usad.features.settings.ui

import androidx.lifecycle.ViewModel
import dev.jmbishop.usad.core.common.coroutines.launchWithErrorHandling
import dev.jmbishop.usad.core.ui.ThemeMode
import dev.jmbishop.usad.features.notification.domain.permission.NotificationPermissionChecker
import dev.jmbishop.usad.features.notification.domain.usecase.UpdateMaintenanceNotificationUseCase
import dev.jmbishop.usad.features.settings.domain.usecase.GetSettingsDataUseCase
import dev.jmbishop.usad.features.settings.domain.usecase.UpdateThemeModeUseCase
import dev.jmbishop.usad.features.settings.ui.state.SettingsUIState
import dev.jmbishop.usad.features.settings.ui.state.UpdateSettingsState
import dev.jmbishop.usad.features.user.domain.usecase.UpdatePreferredDistanceUnitUseCase
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update

class SettingsViewModel(
    private val getSettingsDataUseCase: GetSettingsDataUseCase,
    private val updatePreferredDistanceUnitUseCase: UpdatePreferredDistanceUnitUseCase,
    private val updateMaintenanceNotificationUseCase: UpdateMaintenanceNotificationUseCase,
    private val updateThemeModeUseCase: UpdateThemeModeUseCase,
    private val notificationPermissionChecker: NotificationPermissionChecker
) : ViewModel() {


    private val _uiState: MutableStateFlow<SettingsUIState> =
        MutableStateFlow(SettingsUIState.Loading)
    val uiState = _uiState.asStateFlow()


    init {
        loadSettingsData()
    }

    fun retrySettingsDataLoading() {
        loadSettingsData()
    }

    private fun loadSettingsData() {
        launchWithErrorHandling(
            onError = {
                _uiState.value = SettingsUIState.Error(
                    message = it.message ?: "Failed to load settings data"
                )
            }
        ) {
            getSettingsDataUseCase.invoke().onStart {
                _uiState.value = SettingsUIState.Loading
            }.collect { data ->
                val isNotificationPermissionAllowed =
                    notificationPermissionChecker.isNotificationAllowed()

                _uiState.update { currentState ->
                    SettingsUIState.Success(
                        preferredDistanceUnit = data.preferredDistanceUnit,
                        globalMaintenanceNotificationEnabled =
                            data.globalMaintenanceNotificationEnabled &&
                                    isNotificationPermissionAllowed,
                        notificationPermissionAllowed = isNotificationPermissionAllowed,
                        notificationPermissionRequestToken =
                            (currentState as? SettingsUIState.Success)
                                ?.notificationPermissionRequestToken ?: 0,
                        themeMode = data.themeMode,
                        preferredDistanceUpdateState = (currentState as? SettingsUIState.Success)
                            ?.preferredDistanceUpdateState ?: UpdateSettingsState.Idle,
                        notificationUpdateState = (currentState as? SettingsUIState.Success)
                            ?.notificationUpdateState ?: UpdateSettingsState.Idle,
                        themeUpdateState = (currentState as? SettingsUIState.Success)
                            ?.themeUpdateState ?: UpdateSettingsState.Idle
                    )
                }
            }
        }
    }

    fun onPreferredDistanceUnitChange(unit: DistanceUnit) {
        launchWithErrorHandling(
            onError = { error ->
                _uiState.update { state ->
                    if (state is SettingsUIState.Success) {
                        state.copy(
                            preferredDistanceUpdateState = UpdateSettingsState.Error(
                                message = error.message ?: "Failed to update distance unit"
                            )
                        )
                    } else {
                        state
                    }
                }
            }
        ) {
            _uiState.update { state ->
                if (state is SettingsUIState.Success) {
                    state.copy(
                        preferredDistanceUpdateState = UpdateSettingsState.Loading
                    )
                } else {
                    state
                }
            }

            updatePreferredDistanceUnitUseCase(unit)

            _uiState.update { state ->
                if (state is SettingsUIState.Success) {
                    state.copy(
                        preferredDistanceUpdateState = UpdateSettingsState.Success(
                            message = "Distance unit updated successfully"
                        )
                    )
                } else {
                    state
                }
            }
        }
    }

    fun onMaintenanceNotificationChange(enabled: Boolean) {
        if (enabled && !notificationPermissionChecker.isNotificationAllowed()) {
            launchWithErrorHandling(onError = {}) {
                updateMaintenanceNotificationUseCase(false)
                _uiState.update { state ->
                    if (state is SettingsUIState.Success) {
                        state.copy(
                            globalMaintenanceNotificationEnabled = false,
                            notificationPermissionAllowed = false,
                            notificationPermissionRequestToken =
                                state.notificationPermissionRequestToken + 1,
                            notificationUpdateState = UpdateSettingsState.Idle
                        )
                    } else {
                        state
                    }
                }
            }
            return
        }

        launchWithErrorHandling(
            onError = { error ->
                _uiState.update { state ->
                    if (state is SettingsUIState.Success) {
                        state.copy(
                            notificationUpdateState = UpdateSettingsState.Error(
                                message = error.message
                                    ?: "Failed to update notification settings"
                            )
                        )
                    } else {
                        state
                    }
                }
            }
        ) {
            _uiState.update { state ->
                if (state is SettingsUIState.Success) {
                    state.copy(
                        notificationUpdateState = UpdateSettingsState.Loading
                    )
                } else {
                    state
                }
            }

            updateMaintenanceNotificationUseCase(enabled)

            _uiState.update { state ->
                if (state is SettingsUIState.Success) {
                    state.copy(
                        notificationUpdateState = UpdateSettingsState.Success(
                            message = "Notification settings updated successfully"
                        )
                    )
                } else {
                    state
                }
            }
        }
    }

    fun onNotificationPermissionResult(isGranted: Boolean) {
        if (isGranted) {
            onMaintenanceNotificationChange(true)
            return
        }

        _uiState.update { state ->
            if (state is SettingsUIState.Success) {
                state.copy(
                    globalMaintenanceNotificationEnabled = false,
                    notificationPermissionAllowed = false,
                    notificationUpdateState = UpdateSettingsState.Error(
                        message = "Notifications are blocked in Android settings."
                    )
                )
            } else {
                state
            }
        }
    }

    fun onPreferredDistanceUpdateHandled() {
        _uiState.update { state ->
            if (state is SettingsUIState.Success) {
                state.copy(
                    preferredDistanceUpdateState = UpdateSettingsState.Idle
                )
            } else {
                state
            }
        }
    }

    fun onNotificationUpdateHandled() {
        _uiState.update { state ->
            if (state is SettingsUIState.Success) {
                state.copy(
                    notificationUpdateState = UpdateSettingsState.Idle
                )
            } else {
                state
            }
        }
    }

    fun onThemeModeChange(themeMode: ThemeMode) {
        launchWithErrorHandling(
            onError = { error ->
                _uiState.update { state ->
                    if (state is SettingsUIState.Success) {
                        state.copy(
                            themeUpdateState = UpdateSettingsState.Error(
                                message = error.message ?: "Failed to update theme mode"
                            )
                        )
                    } else {
                        state
                    }
                }
            }
        ) {
            _uiState.update { state ->
                if (state is SettingsUIState.Success) {
                    state.copy(
                        themeUpdateState = UpdateSettingsState.Loading
                    )
                } else {
                    state
                }
            }

            updateThemeModeUseCase(themeMode)

            _uiState.update { state ->
                if (state is SettingsUIState.Success) {
                    state.copy(
                        themeUpdateState = UpdateSettingsState.Success(
                            message = "Theme updated successfully"
                        )
                    )
                } else {
                    state
                }
            }
        }
    }

    fun onThemeUpdateHandled() {
        _uiState.update { state ->
            if (state is SettingsUIState.Success) {
                state.copy(
                    themeUpdateState = UpdateSettingsState.Idle
                )
            } else {
                state
            }
        }
    }

}