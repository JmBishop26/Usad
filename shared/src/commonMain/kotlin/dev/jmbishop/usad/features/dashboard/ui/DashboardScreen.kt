package dev.jmbishop.usad.features.dashboard.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.jmbishop.usad.core.ui.components.UsadButton
import dev.jmbishop.usad.core.ui.components.UsadButtonType
import dev.jmbishop.usad.core.ui.components.UsadErrorScreen
import dev.jmbishop.usad.core.ui.components.UsadLoadingScreen
import dev.jmbishop.usad.core.ui.components.UsadSuccessScreen
import dev.jmbishop.usad.core.ui.enums.BackgroundType
import dev.jmbishop.usad.core.ui.state.DashboardTopBarState
import dev.jmbishop.usad.core.ui.state.FormSaveState
import dev.jmbishop.usad.features.dashboard.ui.components.DashboardComponent
import dev.jmbishop.usad.features.dashboard.ui.state.DashboardUIState
import dev.jmbishop.usad.features.maintenance.ui.components.ExecuteMaintenanceBottomSheet
import dev.jmbishop.usad.features.maintenance.ui.viewmodel.ExecuteMaintenanceViewModel
import org.koin.compose.viewmodel.koinViewModel


@Composable
fun DashboardScreen(
    modifier: Modifier = Modifier,
    onDashboardTopBarState: (DashboardTopBarState) -> Unit,
    onBottomBarVisibilityChange: (Boolean) -> Unit,
    onTopBarVisibilityChange: (Boolean) -> Unit,
    onFABVisibilityChange: (Boolean) -> Unit,
    navigateToAddVehicle: () -> Unit,
    onAddTripClick: (Long) -> Unit,
    onStartTripClick: (Boolean) -> Unit,
    onAdjustOdometerClick: (Long) -> Unit,
    onSeeAllTripClick: (Long) -> Unit,
    onSeeAllMaintenanceClick: (Long) -> Unit,
) {
    val dashboardViewModel: DashboardViewModel = koinViewModel()
    val uiState by dashboardViewModel.uiState.collectAsStateWithLifecycle()

    val executeMaintenanceViewModel: ExecuteMaintenanceViewModel = koinViewModel()
    val executeMaintenanceState by executeMaintenanceViewModel.uiState.collectAsStateWithLifecycle()

    // Handle dashboard top and bottom bar visibility.
    LaunchedEffect(uiState, executeMaintenanceState.formSaveState) {
        val isDashboardVisible = uiState is DashboardUIState.Success &&
                executeMaintenanceState.formSaveState != FormSaveState.Success

        val isMaintenanceProcessing = executeMaintenanceState.formSaveState != FormSaveState.Idle

        onTopBarVisibilityChange(isDashboardVisible)
        onBottomBarVisibilityChange(isDashboardVisible)

        onFABVisibilityChange(
            uiState is DashboardUIState.Success && !isMaintenanceProcessing
        )

        when (val state = uiState) {
            is DashboardUIState.Success -> {
                onDashboardTopBarState(
                    DashboardTopBarState(
                        vehicleList = state.vehicleDropdown,
                        onVehicleSelected = {
                            dashboardViewModel.onVehicleSelected(it)
                        },
                        selectedVehicleName = state.selectedVehicleName,
                        selectedVehicleId = state.selectedVehicleId,
                        navigateToAddVehicle = navigateToAddVehicle,
                        selectedVehicleType = state.selectedVehicleType
                    )
                )
            }

            else -> Unit
        }
    }

    when (val state = uiState) {

        DashboardUIState.Loading -> {
            UsadLoadingScreen(
                isVisible = true,
                heading = "Loading Dashboard",
                message = "Getting your vehicle information ready..."
            )
        }

        is DashboardUIState.Error -> {
            UsadErrorScreen(
                message = state.message,
                onRetry = dashboardViewModel::retryDashboardLoad,
                secondaryAction = {
                    UsadButton(
                        text = "Add Vehicle",
                        onClick = navigateToAddVehicle,
                        type = UsadButtonType.OUTLINED,
                        textStyle = MaterialTheme.typography.labelMedium,
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Add,
                                contentDescription = null
                            )
                        }
                    )
                }
            )
        }

        is DashboardUIState.Success -> {
            val dashboardData = state.dashboardDataModel

            Box(
                modifier = Modifier.fillMaxSize()
            ) {

                // Dashboard content
                DashboardComponent(
                    modifier = modifier,
                    onStartRideClick = {},
                    onAddTripClick = {
                        onAddTripClick(it)
                    },
                    dashboardData = dashboardData,
                    selectedVehicleId = state.selectedVehicleId,
                    onStartTripClick = onStartTripClick,
                    onAdjustOdometerClick = onAdjustOdometerClick,
                    onExecuteMaintenanceClick = { executeMaintenance ->
                        executeMaintenance.selectedMaintenance?.let { maintenanceItem ->
                            executeMaintenanceViewModel.openSheet(
                                maintenanceItem = maintenanceItem,
                                currentOdometer = executeMaintenance.currentOdometer
                            )
                        }
                    },
                    onSeeAllTripClick = onSeeAllTripClick,
                    onSeeAllMaintenanceClick = onSeeAllMaintenanceClick
                )
                when (val saveState = executeMaintenanceState.formSaveState) {

                    FormSaveState.Loading -> {
                        UsadLoadingScreen(
                            heading = "Executing Maintenance",
                            message = "Recording maintenance changes...",
                            background = BackgroundType.OVERLAY,
                            isVisible = true
                        )
                    }

                    is FormSaveState.Error -> {
                        UsadErrorScreen(
                            message = saveState.message,
                            onRetry = executeMaintenanceViewModel::executeMaintenance,
                            secondaryAction = {
                                UsadButton(
                                    text = "Close",
                                    onClick = executeMaintenanceViewModel::dismissSheet,
                                    type = UsadButtonType.OUTLINED
                                )
                            },
                            backgroundType = BackgroundType.OVERLAY
                        )
                    }

                    FormSaveState.Success -> UsadSuccessScreen(
                        title = "Maintenance Completed",
                        message = "Your maintenance has been completed successfully.",
                        onPrimaryAction = executeMaintenanceViewModel::dismissSheet,
                    )

                    FormSaveState.Idle -> {
                        if (executeMaintenanceState.isSheetVisible) {
                            executeMaintenanceState.selectedMaintenance?.let { maintenanceItem ->
                                ExecuteMaintenanceBottomSheet(
                                    maintenanceName = maintenanceItem.name,
                                    maintenanceInterval = maintenanceItem.interval,
                                    odometerReading = executeMaintenanceState.odometerReading,
                                    onOdometerChange = executeMaintenanceViewModel::onOdometerChange,
                                    onConfirm = executeMaintenanceViewModel::executeMaintenance,
                                    onDismiss = executeMaintenanceViewModel::dismissSheet,
                                    preferredDistanceUnit = executeMaintenanceState.preferredDistanceUnit,
                                    errorMessage = executeMaintenanceState.odometerReadingError,
                                    isSaving = executeMaintenanceState.formSaveState == FormSaveState.Loading
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}