package dev.jmbishop.usad.features.vehicle.display.ui

import androidx.lifecycle.ViewModel
import dev.jmbishop.usad.core.common.coroutines.launchWithErrorHandling
import dev.jmbishop.usad.features.vehicle.display.ui.state.VehicleUIState
import dev.jmbishop.usad.features.vehicle.domain.usecase.LoadVehicleUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.onStart

class VehicleViewModel(
    private val loadVehicleUseCase: LoadVehicleUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow<VehicleUIState>(VehicleUIState.Loading)
    val uiState = _uiState.asStateFlow()

    init {
        loadVehicleList()
    }

    fun retryLoadVehicleList() {
        loadVehicleList()
    }

    private fun loadVehicleList() {
        launchWithErrorHandling(
            onError = {
                _uiState.value = VehicleUIState.Error(
                    message = it.message ?: "There is an error fetching vehicle list..."
                )
            }
        ) {
            loadVehicleUseCase.invoke().onStart {
                _uiState.value = VehicleUIState.Loading
            }.collect {
                _uiState.value = VehicleUIState.Success(
                    vehicleModelList = it.vehicleModelList,
                    preferredDistanceUnit = it.preferredDistanceUnit
                )
            }
        }

    }
}