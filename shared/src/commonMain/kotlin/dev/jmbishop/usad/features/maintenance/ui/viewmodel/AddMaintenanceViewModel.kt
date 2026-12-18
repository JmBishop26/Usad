package dev.jmbishop.usad.features.maintenance.ui.viewmodel

import androidx.lifecycle.ViewModel
import dev.jmbishop.usad.core.common.coroutines.launchWithErrorHandling
import dev.jmbishop.usad.core.domain.exception.UserDataNotFoundException
import dev.jmbishop.usad.core.domain.repository.UserDataRepository
import dev.jmbishop.usad.core.ui.state.FormSaveState
import dev.jmbishop.usad.features.maintenance.domain.usecase.AddMaintenanceItemUseCase
import dev.jmbishop.usad.features.maintenance.ui.state.AddMaintenanceUIState
import dev.jmbishop.usad.features.maintenance.ui.util.addMaintenanceItem
import dev.jmbishop.usad.features.maintenance.ui.util.removeMaintenanceItem
import dev.jmbishop.usad.features.maintenance.ui.util.updateMaintenanceInterval
import dev.jmbishop.usad.features.maintenance.ui.util.updateMaintenanceName
import dev.jmbishop.usad.features.maintenance.ui.util.validateMaintenanceItems
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update


class AddMaintenanceViewModel(
    private val userDataRepository: UserDataRepository,
    private val addMaintenanceItemUseCase: AddMaintenanceItemUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddMaintenanceUIState())
    val uiState = _uiState.asStateFlow()

    init {
        fetchPreferredUnit()
    }

    private fun fetchPreferredUnit() {
        launchWithErrorHandling(
            onError = { e ->
                _uiState.update {
                    it.copy(
                        formSaveState = FormSaveState.Error(
                            message = e.message ?: "Failed to fetch user data"
                        )
                    )
                }
            }
        ) {
            val userData = userDataRepository.getUserData()
                ?: throw UserDataNotFoundException()

            _uiState.update {
                it.copy(
                    preferredDistanceUnit = userData.preferredDistanceUnit
                )
            }
        }
    }

    fun onMaintenanceNameChange(id: String, value: String) {
        _uiState.update { currentState ->
            currentState.copy(
                maintenanceItemList = currentState.maintenanceItemList
                    .updateMaintenanceName(id, value)
            )
        }
    }

    fun onMaintenanceIntervalChange(id: String, value: String) {
        _uiState.update { currentState ->
            currentState.copy(
                maintenanceItemList = currentState.maintenanceItemList
                    .updateMaintenanceInterval(id, value)
            )
        }
    }

    fun onAddMaintenanceItem() {
        _uiState.update { currentState ->
            currentState.copy(
                maintenanceItemList = currentState.maintenanceItemList
                    .addMaintenanceItem()
            )
        }
    }

    fun onDeleteMaintenanceItem(id: String) {
        _uiState.update { currentState ->
            currentState.copy(
                maintenanceItemList = currentState.maintenanceItemList
                    .removeMaintenanceItem(id)
            )
        }
    }

    fun onSaveChanges(vehicleId: Long) {
        if (_uiState.value.formSaveState == FormSaveState.Loading) return

        if (validateMaintenanceItems()) {
            saveChanges(vehicleId)
        }
    }

    private fun validateMaintenanceItems(): Boolean {
        val state = _uiState.value

        val validatedItems = state.maintenanceItemList
            .validateMaintenanceItems()

        val updatedState = state.copy(
            maintenanceItemList = validatedItems
        )

        _uiState.update {
            updatedState
        }

        return updatedState.isFormValid
    }

    private fun saveChanges(vehicleId: Long) {
        // Set loading immediately to prevent duplicate submissions.
        _uiState.update {
            it.copy(formSaveState = FormSaveState.Loading)
        }

        launchWithErrorHandling(
            onError = { error ->
                _uiState.update {
                    it.copy(
                        formSaveState = FormSaveState.Error(
                            message = error.message
                                ?: "Failed to add maintenance to vehicle $vehicleId"
                        )
                    )
                }
            }
        ) {
            val state = _uiState.value

            addMaintenanceItemUseCase(
                vehicleId = vehicleId,
                maintenanceItemUiStateList = state.maintenanceItemList
            )

            _uiState.update {
                it.copy(formSaveState = FormSaveState.Success)
            }
        }
    }
}
