package dev.jmbishop.usad.features.trip.display.ui

import androidx.lifecycle.ViewModel
import dev.jmbishop.usad.core.common.coroutines.launchWithErrorHandling
import dev.jmbishop.usad.features.trip.display.state.TripUIState
import dev.jmbishop.usad.features.trip.domain.usecase.LoadTripsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.onStart

class TripViewModel(
    private val loadTripsUseCase: LoadTripsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<TripUIState>(TripUIState.Loading)

    val uiState = _uiState.asStateFlow()

    init {
        loadTrips()
    }

    fun onRetry() {
        loadTrips()
    }

    private fun loadTrips() {
        launchWithErrorHandling(
            onError = { e ->
                _uiState.value = TripUIState.Error(
                    message = e.message ?: "Failed to load trips..."
                )
            }
        ) {
            loadTripsUseCase()
                .onStart {
                    _uiState.value = TripUIState.Loading
                }
                .collect { data ->
                    _uiState.value = TripUIState.Success(
                        allTripModelList = data.tripModelList,
                        preferredDistanceUnit = data.preferredDistanceUnit
                    )
                }
        }
    }
}