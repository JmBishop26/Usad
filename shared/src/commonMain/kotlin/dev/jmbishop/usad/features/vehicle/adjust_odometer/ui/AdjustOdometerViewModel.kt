package dev.jmbishop.usad.features.vehicle.adjust_odometer.ui

import androidx.lifecycle.ViewModel
import dev.jmbishop.usad.core.common.coroutines.launchWithErrorHandling
import dev.jmbishop.usad.core.common.util.meterToUnit
import dev.jmbishop.usad.core.common.util.unitToMeter
import dev.jmbishop.usad.core.common.util.validateStringToLongValues
import dev.jmbishop.usad.core.domain.usecase.ObserveUserVehiclesUseCase
import dev.jmbishop.usad.core.ui.state.FormSaveState
import dev.jmbishop.usad.features.vehicle.adjust_odometer.ui.state.AdjustOdometerData
import dev.jmbishop.usad.features.vehicle.adjust_odometer.ui.state.AdjustOdometerUIState
import dev.jmbishop.usad.features.vehicle.domain.exceptions.VehicleNotFoundException
import dev.jmbishop.usad.features.vehicle.domain.repository.VehicleRepository
import dev.jmbishop.usad.features.vehicle.domain.usecase.AdjustVehicleOdometerUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update

class AdjustOdometerViewModel(
    private val vehicleRepository: VehicleRepository,
    private val observeUserVehiclesUseCase: ObserveUserVehiclesUseCase,
    private val adjustVehicleOdometerUseCase: AdjustVehicleOdometerUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(AdjustOdometerUIState())
    val uiState = _uiState.asStateFlow()

    fun loadVehicleDataById(vehicleId: Long) {
        launchWithErrorHandling(
            onError = {
                val message =
                    it.message ?: "There is an error loading vehicle data. Please try again later."
                _uiState.update { currentState ->
                    currentState.copy(
                        data = AdjustOdometerData.Error(message)
                    )
                }
            }
        ) {
            _uiState.update { currentState ->
                currentState.copy(
                    data = AdjustOdometerData.Loading
                )
            }
            val userData = observeUserVehiclesUseCase.invoke().first()
            val preferredDistanceUnit = userData.userData.preferredDistanceUnit
            val installationId = userData.userData.installationId

            val vehicleData = vehicleRepository.getVehicleById(installationId, vehicleId)
                ?: throw VehicleNotFoundException("There is no vehicle with vehicle ID $vehicleId found")

            _uiState.update { currentState ->
                currentState.copy(
                    data = AdjustOdometerData.Success(
                        preferredDistanceUnit = preferredDistanceUnit,
                        currentOdometerReading = vehicleData.odometerInMeter.meterToUnit(
                            preferredDistanceUnit
                        )
                    ),
                )
            }

        }
    }

    fun onOdometerReadingChange(value: String) {
        val odometer = value.trim()
        val odometerReadingError =
            validateStringToLongValues(value = odometer, fieldName = "Odometer Reading")

        _uiState.update {
            it.copy(
                odometerReading = odometer,
                odometerReadingError = odometerReadingError,
                error = odometerReadingError
            )
        }
    }


    fun saveAdjustedOdometer(vehicleId: Long) {
        launchWithErrorHandling(
            onError = {
                val message = it.message
                    ?: "There was an error updating the odometer. Please try again later."

                _uiState.update { currentState ->
                    currentState.copy(
                        formSaveState = FormSaveState.Error(message)
                    )
                }
            }
        ) {
            val currentState = _uiState.value

            val data =
                currentState.data as? AdjustOdometerData.Success ?: return@launchWithErrorHandling

            val odometerReading = currentState.odometerReading.toLongOrNull()

            if (odometerReading == null || currentState.odometerReadingError != null) {
                return@launchWithErrorHandling
            }

            _uiState.update {
                it.copy(
                    formSaveState = FormSaveState.Loading
                )
            }

            val odometerInMeters = odometerReading.unitToMeter(data.preferredDistanceUnit)

            adjustVehicleOdometerUseCase.invoke(
                vehicleId = vehicleId,
                newOdometerInMeters = odometerInMeters
            )

            _uiState.update {
                it.copy(
                    formSaveState = FormSaveState.Success
                )
            }
        }
    }
}