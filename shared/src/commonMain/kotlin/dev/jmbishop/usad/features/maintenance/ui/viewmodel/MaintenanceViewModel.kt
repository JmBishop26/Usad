package dev.jmbishop.usad.features.maintenance.ui.viewmodel

import androidx.lifecycle.ViewModel
import dev.jmbishop.usad.core.common.coroutines.launchWithErrorHandling
import dev.jmbishop.usad.features.maintenance.domain.usecase.LoadMaintenanceDataUseCase
import dev.jmbishop.usad.features.maintenance.ui.enums.MaintenanceStatus
import dev.jmbishop.usad.features.maintenance.ui.state.MaintenanceUIState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.onStart

class MaintenanceViewModel(
    private val loadMaintenanceUseCase: LoadMaintenanceDataUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<MaintenanceUIState>(MaintenanceUIState.Loading)

    val uiState: StateFlow<MaintenanceUIState> = _uiState.asStateFlow()

    init {
        loadMaintenanceData()
    }

    private fun loadMaintenanceData() {
        launchWithErrorHandling(
            onError = { e ->
                _uiState.value = MaintenanceUIState.Error(
                    message = e.message ?: "Failed to load maintenance list."
                )
            }
        ) {
            loadMaintenanceUseCase()
                .onStart {
                    _uiState.value = MaintenanceUIState.Loading
                }
                .collect { dataModel ->
                    val maintenanceList = dataModel.maintenanceList
                    val upcomingMaintenanceList = maintenanceList.filter {
                        it.status == MaintenanceStatus.DUE ||
                                it.status == MaintenanceStatus.UPCOMING
                    }

                    val overdueMaintenanceList = maintenanceList.filter {
                        it.status == MaintenanceStatus.OVERDUE
                    }

                    _uiState.value = MaintenanceUIState.Success(
                        allMaintenanceItemList = maintenanceList,
                        upcomingMaintenanceItemList = upcomingMaintenanceList,
                        overdueMaintenanceItemList = overdueMaintenanceList,
                        preferredDistanceUnit = dataModel.preferredDistanceUnit
                    )
                }
        }
    }
}