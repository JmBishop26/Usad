package dev.jmbishop.usad.features.trip.manual.ui.state

import dev.jmbishop.usad.core.ui.state.FormSaveState
import dev.jmbishop.usad.features.trip.domain.enums.TripStatus
import dev.jmbishop.usad.features.trip.domain.enums.TripTrackingType
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit
import kotlin.time.Clock
import kotlin.time.Instant

data class AddTripUIState(
    val preferredDistanceUnit: DistanceUnit = DistanceUnit.KM,
    val formSaveState: FormSaveState = FormSaveState.Idle,

    val distanceTraveled: String = "",
    val notes: String = "",

    val distanceTraveledError: String? = null,
    val notesError: String? = null,


    val tripTrackingType: TripTrackingType = TripTrackingType.MANUAL,
    val startedAt: Instant = Clock.System.now(),
    val endedAt: Instant? = null,
    val tripStatus: TripStatus = TripStatus.COMPLETE,
    val avgSpeedMps: Double = 0.0,

    val isSaving: Boolean = false,
    val error: String? = null
) {
    val isAddTripStateValid: Boolean
        get() = distanceTraveled.trim().isNotBlank() &&
                distanceTraveledError == null &&
                notesError == null
}
