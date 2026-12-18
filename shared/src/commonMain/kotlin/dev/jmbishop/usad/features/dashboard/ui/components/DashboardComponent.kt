package dev.jmbishop.usad.features.dashboard.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.jmbishop.usad.core.ui.components.UsadEmptyScreen
import dev.jmbishop.usad.features.dashboard.domain.model.DashboardDataModel
import dev.jmbishop.usad.features.maintenance.ui.state.ExecuteMaintenanceUIState

@Composable
fun DashboardComponent(
    modifier: Modifier = Modifier,
    onStartRideClick: (Long) -> Unit,
    onAddTripClick: (Long) -> Unit,
    dashboardData: DashboardDataModel?,
    selectedVehicleId: Long?,
    onStartTripClick: (Boolean) -> Unit,
    onAdjustOdometerClick: (Long) -> Unit,
    onExecuteMaintenanceClick: (ExecuteMaintenanceUIState) -> Unit,
    onSeeAllTripClick: (Long) -> Unit,
    onSeeAllMaintenanceClick: (Long) -> Unit,
) {
    Column(
        modifier = modifier.verticalScroll(rememberScrollState()).padding(16.dp)
    ) {
        if (dashboardData == null || selectedVehicleId == null) {
            UsadEmptyScreen()
        } else {
            val sectionModifier = Modifier.fillMaxWidth().padding(16.dp)
            val preferredDistanceUnit = dashboardData.preferredDistanceUnit
            MileageCard(
                sectionModifier,
                dashboardData.mileageCardData,
                preferredDistanceUnit = preferredDistanceUnit,
                onAdjustOdometerClick = { onAdjustOdometerClick(selectedVehicleId) },
                onExecuteMaintenanceClick = {
                    onExecuteMaintenanceClick(it.copy(preferredDistanceUnit = preferredDistanceUnit))
                }
            )

            Spacer(modifier = Modifier.height(16.dp))

            TodayRideSummaryCard(
                columnSectionModifier = sectionModifier,
                onStartRideClick = onStartRideClick,
                onAddTripClick = onAddTripClick,
                tripCardData = dashboardData.tripCardData,
                preferredDistanceUnit = preferredDistanceUnit,
                onSeeAllTripsClick = onSeeAllTripClick,
                selectedVehicleId = selectedVehicleId,
                onStartTripClick = onStartTripClick
            )

            Spacer(modifier = Modifier.height(16.dp))

            MaintenanceCard(
                columnSectionModifier = sectionModifier,
                maintenanceItemModels = dashboardData.maintenanceItemModelList,
                preferredDistanceUnit = preferredDistanceUnit,
                onSeeAllMaintenanceClick = onSeeAllMaintenanceClick,
                selectedVehicleId = selectedVehicleId,
            )
        }
    }
}