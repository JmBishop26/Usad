package dev.jmbishop.usad.core.ui.event

sealed interface FormNavigationEvent {
    data object NavigateToDashboard : FormNavigationEvent
}