package dev.jmbishop.usad.features.settings.ui

import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.jmbishop.usad.core.ui.components.UsadErrorScreen
import dev.jmbishop.usad.core.ui.components.UsadLoadingScreen
import dev.jmbishop.usad.features.notification.ui.components.NotificationPermissionRequester
import dev.jmbishop.usad.features.settings.ui.components.SettingsComponents
import dev.jmbishop.usad.features.settings.ui.state.SettingsUIState
import dev.jmbishop.usad.features.settings.ui.state.UpdateSettingsState
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun SettingsScreen(
    modifier: Modifier = Modifier,
    snackbarHostState: SnackbarHostState,
    onAboutAppClick: () -> Unit
) {
    val viewModel: SettingsViewModel = koinViewModel<SettingsViewModel>()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    if (uiState is SettingsUIState.Success) {
        val state = uiState as SettingsUIState.Success

        NotificationPermissionRequester(
            requestToken = state.notificationPermissionRequestToken,
            onPermissionResult = viewModel::onNotificationPermissionResult
        )

        LaunchedEffect(state.preferredDistanceUpdateState) {
            when (val updateState = state.preferredDistanceUpdateState) {
                is UpdateSettingsState.Success,
                is UpdateSettingsState.Error -> {
                    snackbarHostState.showSnackbar(
                        message = when (updateState) {
                            is UpdateSettingsState.Success -> updateState.message
                            is UpdateSettingsState.Error -> updateState.message
                        }
                    )

                    viewModel.onPreferredDistanceUpdateHandled()
                }

                else -> Unit
            }
        }

        LaunchedEffect(state.notificationUpdateState) {
            when (val updateState = state.notificationUpdateState) {
                is UpdateSettingsState.Success,
                is UpdateSettingsState.Error -> {
                    snackbarHostState.showSnackbar(
                        message = when (updateState) {
                            is UpdateSettingsState.Success -> updateState.message
                            is UpdateSettingsState.Error -> updateState.message
                        }
                    )

                    viewModel.onNotificationUpdateHandled()
                }

                else -> Unit
            }
        }

        LaunchedEffect(state.themeUpdateState) {
            when (val updateState = state.themeUpdateState) {
                is UpdateSettingsState.Success,
                is UpdateSettingsState.Error -> {
                    snackbarHostState.showSnackbar(
                        message = when (updateState) {
                            is UpdateSettingsState.Success -> updateState.message
                            is UpdateSettingsState.Error -> updateState.message
                        }
                    )

                    viewModel.onThemeUpdateHandled()
                }

                else -> Unit
            }
        }
    }

    when (val state = uiState) {
        is SettingsUIState.Error -> UsadErrorScreen(
            message = "Unable to load settings. Please try again.",
            onRetry = { viewModel.retrySettingsDataLoading() }
        )

        is SettingsUIState.Loading -> UsadLoadingScreen()

        is SettingsUIState.Success -> {
            SettingsComponents(
                modifier = modifier,
                state = state,
                onPreferredDistanceUnitChange = {
                    viewModel.onPreferredDistanceUnitChange(it)
                },
                onMaintenanceNotificationChange = {
                    viewModel.onMaintenanceNotificationChange(it)
                },
                onThemeModeChange = {
                    viewModel.onThemeModeChange(it)
                },
                onAboutAppClick = onAboutAppClick
            )
        }
    }

    SnackbarHost(hostState = snackbarHostState)
}