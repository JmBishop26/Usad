package dev.jmbishop.usad.features.trip.manual.ui

import androidx.lifecycle.ViewModel
import dev.jmbishop.usad.core.common.coroutines.launchWithErrorHandling
import dev.jmbishop.usad.core.common.util.validateString
import dev.jmbishop.usad.core.common.util.validateStringToLongValues
import dev.jmbishop.usad.core.domain.repository.UserDataRepository
import dev.jmbishop.usad.core.ui.state.FormSaveState
import dev.jmbishop.usad.features.notification.ui.viewmodel.NotificationViewModel
import dev.jmbishop.usad.features.trip.domain.usecase.AddManualTripUseCase
import dev.jmbishop.usad.features.trip.manual.ui.state.AddTripUIState
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class AddTripViewModel(
    private val userDataRepository: UserDataRepository,
    private val addManualTripUseCase: AddManualTripUseCase,
    private val notificationViewModel: NotificationViewModel,
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddTripUIState())
    val uiState = _uiState.asStateFlow()

    init {
        launchWithErrorHandling(
            onError = {
                _uiState.update { currentState ->
                    currentState.copy(
                        preferredDistanceUnit = DistanceUnit.KM
                    )
                }
            }
        ) {
            val userData = userDataRepository.getUserData()

            _uiState.update { currentState ->
                currentState.copy(
                    preferredDistanceUnit =
                        userData?.preferredDistanceUnit ?: DistanceUnit.KM
                )
            }
        }
    }

    fun onDistanceTraveledChange(value: String) {
        val distance = value.trim()
        val distanceTravelledError = validateStringToLongValues(
            value = distance,
            fieldName = "Distance Traveled",
            mustBeGreaterThanZero = true
        )

        _uiState.update {
            it.copy(
                distanceTraveled = distance,
                distanceTraveledError = distanceTravelledError
            )
        }
    }

    fun onNotesChange(value: String) {
        val errorMessage = validateString(
            value = value,
            required = false,
            fieldName = "Notes"
        )

        _uiState.update {
            it.copy(
                notes = value,
                notesError = errorMessage
            )
        }
    }

    fun onSaveChanges(vehicleId: Long) {
        if (_uiState.value.formSaveState == FormSaveState.Loading) return

        if (validateAddTripValues()) {
            saveChanges(vehicleId)
        }
    }

    private fun saveChanges(vehicleId: Long) {
        launchWithErrorHandling(
            onError = { error ->
                _uiState.update {
                    it.copy(
                        formSaveState = FormSaveState.Error(
                            message = error.message ?: "Failed to save trip."
                        )
                    )
                }
            }
        ) {
            _uiState.update {
                it.copy(formSaveState = FormSaveState.Loading)
            }

            val state = _uiState.value

            val notificationList = addManualTripUseCase.invoke(
                vehicleId,
                state.preferredDistanceUnit,
                state
            )

            _uiState.update {
                it.copy(formSaveState = FormSaveState.Success)
            }

            notificationViewModel.showNotifications(notificationList)
            println("Notifications returned: ${notificationList.size}")
        }
    }

    private fun validateAddTripValues(): Boolean {
        val state = _uiState.value

        val distanceTraveled = state.distanceTraveled.trim()
        val notes = state.notes.trim()

        val distanceTraveledError = validateStringToLongValues(
            value = distanceTraveled,
            fieldName = "Distance Traveled",
            mustBeGreaterThanZero = true
        )

        val notesError = validateString(
            value = notes,
            required = false,
            fieldName = "Notes",
            maxLength = 70,
        )

        val updatedState = state.copy(
            distanceTraveled = distanceTraveled,
            notes = notes,
            distanceTraveledError = distanceTraveledError,
            notesError = notesError
        )

        _uiState.update {
            updatedState
        }

        return updatedState.isAddTripStateValid
    }
}