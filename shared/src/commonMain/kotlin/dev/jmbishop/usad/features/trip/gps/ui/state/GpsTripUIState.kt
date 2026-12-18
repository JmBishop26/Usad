package dev.jmbishop.usad.features.trip.gps.ui.state

import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit.KM

data class GpsTripUIState(
    val startedAtDate: String = "",
    val distanceLabel: String = "0.0 km",
    val durationLabel: String = "00:00:00",
    val currentSpeedLabel: String = "0.0 kph",
    val preferredDistanceUnit: DistanceUnit = KM,
    val isTripStarted: Boolean = false,
    val isPaused: Boolean = false,
    val showBackNavigationConfirmation: Boolean = false,
    val showEndTripConfirmation: Boolean = false,
    val pendingBackNavigation: Boolean = false,
    val pendingSummaryNavigationData: GpsTripSummaryNavigationData? = null,
    val errorMessage: String? = null,
)
