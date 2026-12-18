package dev.jmbishop.usad.features.splash.ui.state

sealed interface SplashUIState {
    data object Loading : SplashUIState
    data object NavigateToDashboard : SplashUIState
    data object NavigateToWelcome : SplashUIState
}