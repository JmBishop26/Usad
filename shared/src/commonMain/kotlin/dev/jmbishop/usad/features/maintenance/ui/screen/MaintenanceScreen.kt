package dev.jmbishop.usad.features.maintenance.ui.screen

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.jmbishop.usad.core.ui.components.UsadErrorScreen
import dev.jmbishop.usad.core.ui.components.UsadLoadingScreen
import dev.jmbishop.usad.features.maintenance.ui.components.MaintenanceComponent
import dev.jmbishop.usad.features.maintenance.ui.state.MaintenanceUIState
import dev.jmbishop.usad.features.maintenance.ui.viewmodel.MaintenanceViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun MaintenanceScreen(
    modifier: Modifier,
    onAddMaintenanceClick: () -> Unit,
    onMaintenanceDetailsClick: (Long) -> Unit,
) {
    val viewModel: MaintenanceViewModel = koinViewModel<MaintenanceViewModel>()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()


    when (val state = uiState) {
        is MaintenanceUIState.Error -> {
            UsadErrorScreen(
                onRetry = {},
                message = (uiState as MaintenanceUIState.Error).message
            )
        }

        MaintenanceUIState.Loading -> UsadLoadingScreen(
            heading = "Loading Maintenance",
            message = "Fetching your maintenance schedules..."
        )

        is MaintenanceUIState.Success -> MaintenanceComponent(
            modifier = modifier,
            allMaintenanceItemList = state.allMaintenanceItemList,
            upcomingMaintenanceItemList = state.upcomingMaintenanceItemList,
            overdueMaintenanceItemList = state.overdueMaintenanceItemList,
            onAddMaintenance = onAddMaintenanceClick,
            preferredDistanceUnit = state.preferredDistanceUnit,
            onMaintenanceDetailsClick = onMaintenanceDetailsClick
        )
    }


}