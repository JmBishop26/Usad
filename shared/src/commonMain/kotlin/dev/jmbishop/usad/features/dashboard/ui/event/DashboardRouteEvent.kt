package dev.jmbishop.usad.features.dashboard.ui.event

sealed interface DashboardRouteEvent {
    data object NavigateToEmptyDashboard : DashboardRouteEvent
}