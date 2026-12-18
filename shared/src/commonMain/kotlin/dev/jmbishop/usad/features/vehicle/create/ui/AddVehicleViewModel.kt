package dev.jmbishop.usad.features.vehicle.create.ui

import androidx.lifecycle.ViewModel
import dev.jmbishop.usad.core.common.coroutines.launchWithErrorHandling
import dev.jmbishop.usad.core.common.util.validateString
import dev.jmbishop.usad.core.common.util.validateStringToLongValues
import dev.jmbishop.usad.core.domain.model.DropdownModel
import dev.jmbishop.usad.core.ui.state.FormSaveState
import dev.jmbishop.usad.features.maintenance.ui.util.addMaintenanceItem
import dev.jmbishop.usad.features.maintenance.ui.util.removeMaintenanceItem
import dev.jmbishop.usad.features.maintenance.ui.util.updateMaintenanceInterval
import dev.jmbishop.usad.features.maintenance.ui.util.updateMaintenanceName
import dev.jmbishop.usad.features.vehicle.create.ui.enums.AddVehicleStep
import dev.jmbishop.usad.features.vehicle.create.ui.state.AddVehicleUIState
import dev.jmbishop.usad.features.vehicle.create.ui.state.VehicleTypesUIState
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit
import dev.jmbishop.usad.features.vehicle.domain.exceptions.DuplicateVehicleNameException
import dev.jmbishop.usad.features.vehicle.domain.model.VehicleTypeModel
import dev.jmbishop.usad.features.vehicle.domain.repository.VehicleTypeRepository
import dev.jmbishop.usad.features.vehicle.domain.usecase.AddVehicleUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update

class AddVehicleViewModel(
    private val vehicleTypeRepository: VehicleTypeRepository,
    private val addVehicleUseCase: AddVehicleUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddVehicleUIState())
    val uiState = _uiState.asStateFlow()

    init {
        getVehicleTypes()
    }

    fun retryGetVehicleTypes() {
        getVehicleTypes()
    }

    private fun getVehicleTypes() {
        _uiState.update {
            it.copy(
                vehicleTypesState = VehicleTypesUIState.Loading
            )
        }

        launchWithErrorHandling(
            onError = { error ->
                _uiState.update {
                    it.copy(
                        vehicleTypesState = VehicleTypesUIState.Error(
                            message = error.message ?: "Failed to load values."
                        )
                    )
                }
            }
        ) {
            _uiState.update {
                it.copy(
                    vehicleTypesState = VehicleTypesUIState.Success(
                        vehicleTypes = vehicleTypeRepository.getVehicleTypes().first(),
                        odometerUnitDropdown = DistanceUnit.entries.map { unit ->
                            DropdownModel(
                                name = unit.name,
                                value = unit.name
                            )
                        }
                    )
                )
            }
        }
    }

//vehicle

    fun onVehicleNameChange(value: String) {
        val errorMessage =
            validateString(value = value, required = true, fieldName = "Vehicle Name")

        _uiState.update {
            it.copy(
                vehicleName = value,
                vehicleNameError = errorMessage,
                errorMessage = errorMessage
            )
        }
    }

    fun onVehicleTypeChange(value: VehicleTypeModel?) {
        val vehicleTypeError = if (value == null) {
            "Vehicle Type is required"
        } else null
        _uiState.update {
            it.copy(
                vehicleType = value,
                vehicleTypeError = vehicleTypeError
            )
        }
    }

    fun onVehicleBrandChange(value: String) {
        val errorMessage =
            validateString(value = value, required = false, fieldName = "Vehicle Brand")

        _uiState.update {
            it.copy(
                vehicleBrand = value,
                vehicleBrandError = errorMessage,
                errorMessage = errorMessage
            )
        }
    }

    fun onVehicleModelChange(value: String) {
        val errorMessage =
            validateString(value = value, required = false, fieldName = "Vehicle Model")
        _uiState.update {
            it.copy(
                vehicleModel = value,
                vehicleModelError = errorMessage,
                errorMessage = errorMessage
            )
        }
    }

    private fun validateVehicleStep(): Boolean {
        val state = _uiState.value

        val vehicleTypeError = if (state.vehicleType == null) {
            "Vehicle Type is required"
        } else null

        val vehicleNameError = validateString(
            value = state.vehicleName,
            required = true,
            fieldName = "Vehicle Name"
        )

        val brandError = validateString(
            value = state.vehicleBrand,
            required = false,
            fieldName = "Vehicle Brand"
        )

        val modelError = validateString(
            value = state.vehicleModel,
            required = false,
            fieldName = "Vehicle Model"
        )

        _uiState.update {
            it.copy(
                vehicleTypeError = vehicleTypeError,
                vehicleNameError = vehicleNameError,
                vehicleBrandError = brandError,
                vehicleModelError = modelError
            )
        }

        return state.vehicleName.trim().isNotBlank() &&
                state.vehicleType != null &&
                vehicleTypeError == null &&
                vehicleNameError == null &&
                brandError == null &&
                modelError == null
    }

//odo

    fun onOdometerReadingChanged(value: String) {
        val odometer = value.trim()
        val odometerReadingError =
            validateStringToLongValues(value = odometer, fieldName = "Odometer Reading")

        _uiState.update {
            it.copy(
                odometerReading = odometer,
                odometerReadingError = odometerReadingError,
                errorMessage = odometerReadingError
            )
        }
    }

    fun onPreferredDistanceUnitChanged(value: String) {
        _uiState.update {
            it.copy(preferredDistanceUnit = DistanceUnit.valueOf(value.trim()))
        }
    }

    private fun validateOdometerStep(): Boolean {
        val state = _uiState.value
        val odometer = state.odometerReading.trim()
        val odometerReadingError =
            validateStringToLongValues(value = odometer, fieldName = "Odometer Reading")

        _uiState.update {
            it.copy(odometerReadingError = odometerReadingError)
        }

        return state.isOdometerStepValid
    }

//maintenance

    fun onAddMaintenanceLaterChange(value: Boolean) {

        _uiState.update {
            it.copy(
                addMaintenanceLater = value,
                maintenanceNameError = null,
                maintenanceIntervalError = null
            )
        }
    }

    fun onMaintenanceNameChange(id: String, value: String) {
        _uiState.update { currentState ->
            currentState.copy(
                maintenanceItemList = currentState.maintenanceItemList.updateMaintenanceName(
                    id,
                    value
                )
            )
        }
    }

    fun onMaintenanceIntervalChange(id: String, value: String) {
        _uiState.update { currentState ->
            currentState.copy(
                maintenanceItemList = currentState.maintenanceItemList.updateMaintenanceInterval(
                    id,
                    value
                )
            )
        }
    }

    fun onAddMaintenanceItem() {
        _uiState.update { currentState ->
            currentState.copy(
                maintenanceItemList = currentState.maintenanceItemList.addMaintenanceItem()
            )
        }
    }

    fun onDeleteMaintenanceItem(id: String) {
        _uiState.update { currentState ->
            currentState.copy(
                maintenanceItemList = currentState.maintenanceItemList.removeMaintenanceItem(id)
            )
        }
    }

    private fun validateMaintenanceStep(): Boolean {
        val state = _uiState.value

        // maintenance is optional
        if (state.addMaintenanceLater) {
            _uiState.update {
                it.copy(
                    maintenanceItemList = it.maintenanceItemList.map { item ->
                        item.copy(
                            nameError = null,
                            intervalError = null
                        )
                    }
                )
            }
            return true
        }

        // at least one maintenance item is required if setup later is false
        if (state.maintenanceItemList.isEmpty()) {
            return false
        }

        val updatedList = state.maintenanceItemList.map { item ->
            val nameError = validateString(value = item.name, required = true, "Item Name")

            val intervalError = validateStringToLongValues(
                value = item.interval,
                fieldName = "Interval",
                mustBeGreaterThanZero = true,
            )

            item.copy(
                nameError = nameError,
                intervalError = intervalError
            )
        }

        _uiState.update {
            it.copy(maintenanceItemList = updatedList)
        }

        return updatedList.all { item ->
            item.nameError == null && item.intervalError == null
        }
    }


    //navigation
    fun onNext() {
        when (_uiState.value.currentStep) {
            AddVehicleStep.VEHICLE -> {
                if (validateVehicleStep()) {
                    _uiState.update {
                        it.copy(
                            currentStep = AddVehicleStep.ODOMETER,
                            errorMessage = null
                        )
                    }
                }
            }

            AddVehicleStep.ODOMETER -> {
                if (validateOdometerStep()) {
                    _uiState.update {
                        it.copy(
                            currentStep = AddVehicleStep.MAINTENANCE,
                            errorMessage = null
                        )
                    }
                }
            }

            AddVehicleStep.MAINTENANCE -> {
                if (validateMaintenanceStep()) {
                    saveVehicle()
                }
            }
        }
    }

    fun onBack() {
        _uiState.update { state ->
            when (state.currentStep) {
                AddVehicleStep.VEHICLE -> state

                AddVehicleStep.ODOMETER ->
                    state.copy(currentStep = AddVehicleStep.VEHICLE)

                AddVehicleStep.MAINTENANCE ->
                    state.copy(currentStep = AddVehicleStep.ODOMETER)
            }
        }
    }

    //save sate
    private fun saveVehicle() {
        if (_uiState.value.isSaving) return

        launchWithErrorHandling(
            onError = { e ->
                when (e) {
                    is DuplicateVehicleNameException -> {
                        _uiState.update {
                            it.copy(
                                currentStep = AddVehicleStep.VEHICLE,
                                vehicleNameError = "Vehicle name already exists.",
                                formSaveState = FormSaveState.Idle
                            )
                        }
                    }

                    else -> {
                        _uiState.update {
                            it.copy(
                                formSaveState = FormSaveState.Error(
                                    message = e.message ?: "Failed to save vehicle..."
                                )
                            )
                        }
                    }
                }

            },
            onFinally = {
                _uiState.update {
                    it.copy(isSaving = false)
                }
            }
        ) {
            _uiState.update {
                it.copy(
                    formSaveState = FormSaveState.Loading
                )
            }

            addVehicleUseCase.invoke(_uiState.value)

            _uiState.update {
                it.copy(
                    formSaveState = FormSaveState.Success
                )
            }
        }
    }
}