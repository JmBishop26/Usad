package dev.jmbishop.usad.features.vehicle.create.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.jmbishop.usad.core.ui.components.UsadErrorScreen
import dev.jmbishop.usad.core.ui.components.UsadLoadingScreen
import dev.jmbishop.usad.core.ui.enums.BackgroundType
import dev.jmbishop.usad.features.vehicle.create.ui.AddVehicleViewModel
import dev.jmbishop.usad.features.vehicle.create.ui.components.stepscreen.FormStepsSection
import dev.jmbishop.usad.features.vehicle.create.ui.components.stepscreen.MaintenanceStep
import dev.jmbishop.usad.features.vehicle.create.ui.components.stepscreen.OdometerStep
import dev.jmbishop.usad.features.vehicle.create.ui.components.stepscreen.VehicleStep
import dev.jmbishop.usad.features.vehicle.create.ui.enums.AddVehicleStep
import dev.jmbishop.usad.features.vehicle.create.ui.state.VehicleTypesUIState

@Composable
fun AddVehicleComponent(
    modifier: Modifier = Modifier,
    viewModel: AddVehicleViewModel,
) {
    val state by viewModel.uiState.collectAsState()

    Box(modifier = Modifier.fillMaxSize()) {
        when (val vehicleTypeState = state.vehicleTypesState) {
            is VehicleTypesUIState.Loading -> UsadLoadingScreen()

            is VehicleTypesUIState.Success -> {
                Column(
                    modifier = modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {

                    FormStepsSection(currentStep = state.currentStep)

                    Spacer(modifier = Modifier.height(24.dp))

                    Box(modifier = Modifier.weight(1f)) {
                        when (state.currentStep) {
                            AddVehicleStep.VEHICLE -> {
                                VehicleStep(
                                    state = state,
                                    onVehicleTypeChange = { viewModel.onVehicleTypeChange(it) },
                                    onVehicleNameChange = { viewModel.onVehicleNameChange(it) },
                                    onBrandChange = { viewModel.onVehicleBrandChange(it) },
                                    onModelChange = { viewModel.onVehicleModelChange(it) },
                                    onNextButtonClick = { viewModel.onNext() },
                                    vehicleTypeList = vehicleTypeState.vehicleTypes
                                )
                            }

                            AddVehicleStep.ODOMETER -> {
                                OdometerStep(
                                    onNextButtonClick = { viewModel.onNext() },
                                    onBackButtonClick = { viewModel.onBack() },
                                    state = state,
                                    onOdometerValueChange = { viewModel.onOdometerReadingChanged(it) },
                                    onOdometerUnitChange = {
                                        viewModel.onPreferredDistanceUnitChanged(
                                            it
                                        )
                                    },
                                    dropdownModelList = vehicleTypeState.odometerUnitDropdown
                                )
                            }

                            AddVehicleStep.MAINTENANCE -> {
                                MaintenanceStep(
                                    onBackButtonClick = { viewModel.onBack() },
                                    onSaveButtonClick = { viewModel.onNext() },
                                    state = state,
                                    onMaintenanceNameChange = { id, value ->
                                        viewModel.onMaintenanceNameChange(id, value)
                                    },
                                    onMaintenanceIntervalChange = { id, value ->
                                        viewModel.onMaintenanceIntervalChange(id, value)
                                    },
                                    onAddMaintenanceChange = {
                                        viewModel.onAddMaintenanceLaterChange(
                                            it
                                        )
                                    },
                                    onAddMaintenanceItemClick = { viewModel.onAddMaintenanceItem() },
                                    onDeleteMaintenanceItem = { viewModel.onDeleteMaintenanceItem(it) }
                                )
                            }
                        }
                    }

                }
            }

            is VehicleTypesUIState.Error -> UsadErrorScreen(
                onRetry = { viewModel.retryGetVehicleTypes() },
                message = vehicleTypeState.message
            )

        }

        UsadLoadingScreen(
            background = BackgroundType.OVERLAY,
            message = "Saving your vehicle...",
            isVisible = state.isSaving
        )
    }


}

