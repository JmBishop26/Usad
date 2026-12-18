package dev.jmbishop.usad.features.maintenance.ui.viewmodel

import androidx.lifecycle.ViewModel
import dev.jmbishop.usad.core.common.coroutines.launchWithErrorHandling
import dev.jmbishop.usad.core.common.util.unitToMeter
import dev.jmbishop.usad.core.ui.state.FormSaveState
import dev.jmbishop.usad.features.maintenance.domain.model.MaintenanceItemModel
import dev.jmbishop.usad.features.maintenance.domain.usecase.ExecuteMaintenanceUseCase
import dev.jmbishop.usad.features.maintenance.ui.state.ExecuteMaintenanceUIState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ExecuteMaintenanceViewModel(
    private val executeMaintenanceUseCase: ExecuteMaintenanceUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(ExecuteMaintenanceUIState())
    val uiState = _uiState.asStateFlow()

    fun openSheet(
        maintenanceItem: MaintenanceItemModel,
        currentOdometer: Long
    ) {
        _uiState.update {
            it.copy(
                isSheetVisible = true,
                selectedMaintenance = maintenanceItem,
                currentOdometer = currentOdometer,
                odometerReading = currentOdometer.toString(),
                odometerReadingError = null,
                formSaveState = FormSaveState.Idle
            )
        }
    }

    fun onOdometerChange(value: String) {
        if (value.isNotEmpty() && value.toLongOrNull() == null) return

        _uiState.update {
            it.copy(
                odometerReading = value,
                odometerReadingError = null
            )
        }
    }

    fun dismissSheet() {
        if (_uiState.value.formSaveState == FormSaveState.Loading) return

        _uiState.update {
            ExecuteMaintenanceUIState()
        }
    }

    fun executeMaintenance() {
        val state = _uiState.value
        val maintenance = state.selectedMaintenance ?: return
        val odometer = state.odometerReading.toLongOrNull()

        if (state.formSaveState == FormSaveState.Loading) return

        if (odometer == null || odometer <= 0L) {
            _uiState.update {
                it.copy(
                    odometerReadingError = "Please enter a valid odometer reading."
                )
            }
            return
        }

        if (odometer < state.currentOdometer) {
            _uiState.update {
                it.copy(
                    odometerReadingError = "Odometer reading cannot be lower than the current odometer."
                )
            }
            return
        }

        launchWithErrorHandling(
            onError = { e ->
                _uiState.update {
                    it.copy(
                        formSaveState = FormSaveState.Error(
                            e.message ?: "Failed to complete maintenance."
                        )
                    )
                }
            }
        ) {
            _uiState.update {
                it.copy(
                    formSaveState = FormSaveState.Loading,
                    odometerReadingError = null
                )
            }

            val odometerInMeters = odometer.unitToMeter(
                state.preferredDistanceUnit
            )

            executeMaintenanceUseCase(
                maintenanceId = maintenance.id,
                odometerInMeters = odometerInMeters
            )

            _uiState.update {
                it.copy(formSaveState = FormSaveState.Success)
            }
        }
    }
}