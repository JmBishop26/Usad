package dev.jmbishop.usad.features.dashboard.ui

import androidx.lifecycle.ViewModel
import dev.jmbishop.usad.core.common.coroutines.launchWithErrorHandling
import dev.jmbishop.usad.core.domain.repository.UserDataRepository
import dev.jmbishop.usad.features.dashboard.domain.usecase.LoadDashboardUseCase
import dev.jmbishop.usad.features.dashboard.ui.state.DashboardUIState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.onStart

class DashboardViewModel(
    private val loadDashboardUseCase: LoadDashboardUseCase,
    private val userDataRepository: UserDataRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<DashboardUIState>(DashboardUIState.Loading)

    val uiState: StateFlow<DashboardUIState> = _uiState.asStateFlow()

    init {
        loadDashboardData()
    }

    fun retryDashboardLoad() {
        loadDashboardData()
    }

    private fun loadDashboardData() {
        launchWithErrorHandling(
            onError = { exception ->
                _uiState.value = DashboardUIState.Error(
                    message = exception.message
                        ?: "Something went wrong! Please try again."
                )
            }
        ) {
            loadDashboardUseCase()
                .onStart {
                    _uiState.value = DashboardUIState.Loading
                }
                .collect { result ->
                    _uiState.value = DashboardUIState.Success(
                        vehicleDropdown = result.vehicleDropdownModelList,
                        selectedVehicleName = result.selectedVehicleName,
                        selectedVehicleId = result.selectedVehicleId,
                        selectedVehicleType = result.selectedVehicleType,
                        dashboardDataModel = result.dashboardDataModel,
                    )
                }
        }
    }

    fun onVehicleSelected(vehicleId: Long) {
        launchWithErrorHandling(
            onError = { exception ->
                _uiState.value = DashboardUIState.Error(
                    message = exception.message
                        ?: "Something went wrong! Please try again."
                )
            }
        ) {
            userDataRepository.updateActiveVehicleId(vehicleId)
        }
    }
}