package dev.jmbishop.usad.features.maintenance.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import dev.jmbishop.usad.core.ui.components.UsadButton
import dev.jmbishop.usad.core.ui.components.UsadEmptyScreen
import dev.jmbishop.usad.core.ui.components.UsadTabComponent
import dev.jmbishop.usad.features.maintenance.domain.model.MaintenanceItemModel
import dev.jmbishop.usad.features.maintenance.ui.enums.MaintenanceFilter
import dev.jmbishop.usad.features.maintenance.ui.state.MaintenanceEmptyState
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit


@Composable
fun MaintenanceComponent(
    modifier: Modifier = Modifier,
    allMaintenanceItemList: List<MaintenanceItemModel>,
    upcomingMaintenanceItemList: List<MaintenanceItemModel>,
    overdueMaintenanceItemList: List<MaintenanceItemModel>,
    onAddMaintenance: () -> Unit,
    preferredDistanceUnit: DistanceUnit,
    onMaintenanceDetailsClick: (Long) -> Unit,
) {
    var selectedFilter by remember {
        mutableStateOf(MaintenanceFilter.ALL)
    }

    val filteredMaintenanceList = when (selectedFilter) {
        MaintenanceFilter.ALL -> allMaintenanceItemList
        MaintenanceFilter.UPCOMING -> upcomingMaintenanceItemList
        MaintenanceFilter.OVERDUE -> overdueMaintenanceItemList
    }

    val emptyState = when (selectedFilter) {
        MaintenanceFilter.ALL -> MaintenanceEmptyState(
            gifResource = "files/loading-vehicle.gif",
            heading = "No Maintenance Yet",
            body = "Keep track of your vehicle's maintenance by adding your first maintenance schedule.",
            showAction = true
        )

        MaintenanceFilter.UPCOMING -> MaintenanceEmptyState(
            gifResource = "files/loading-vehicle.gif",
            heading = "No Upcoming Maintenance",
            body = "You're all caught up! You can add a maintenance schedule to keep track of your vehicle's next service.",
            showAction = true
        )

        MaintenanceFilter.OVERDUE -> MaintenanceEmptyState(
            gifResource = "files/loading-vehicle.gif",
            heading = "No Overdue Maintenance",
            body = "Great! Your vehicle has no overdue maintenance schedules.",
            showAction = false
        )
    }

    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = "Maintenance",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold
                    )
                )

                Text(
                    text = "Keep your vehicle in top condition.",
                    style = MaterialTheme.typography.labelMedium
                )
            }

            IconButton(
                onClick = onAddMaintenance,
                colors = IconButtonDefaults.iconButtonColors(
                    containerColor = MaterialTheme.colorScheme.outlineVariant
                )
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add Maintenance Item"
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        UsadTabComponent(
            tabs = MaintenanceFilter.entries,
            selectedTab = selectedFilter,
            onTabSelected = {
                selectedFilter = it
            },
            tabLabel = { filter ->
                when (filter) {
                    MaintenanceFilter.ALL ->
                        "ALL (${allMaintenanceItemList.size})"

                    MaintenanceFilter.UPCOMING ->
                        "UPCOMING (${upcomingMaintenanceItemList.size})"

                    MaintenanceFilter.OVERDUE ->
                        "OVERDUE (${overdueMaintenanceItemList.size})"
                }
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (filteredMaintenanceList.isEmpty()) {
            UsadEmptyScreen(
                heading = emptyState.heading,
                body = emptyState.body,
                action = if (emptyState.showAction) {
                    {
                        UsadButton(
                            text = "Add Maintenance",
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Add,
                                    contentDescription = "Add Maintenance"
                                )
                            },
                            onClick = onAddMaintenance
                        )
                    }
                } else {
                    null
                },
                resource = emptyState.gifResource
            )
        } else {
            when (selectedFilter) {
                MaintenanceFilter.ALL -> {
                    if (overdueMaintenanceItemList.isNotEmpty()) {
                        MaintenanceItemSection(
                            title = "Overdue",
                            maintenanceList = overdueMaintenanceItemList,
                            onMaintenanceDetailsClick = onMaintenanceDetailsClick,
                            preferredDistanceUnit = preferredDistanceUnit
                        )
                    }

                    if (
                        overdueMaintenanceItemList.isNotEmpty() &&
                        upcomingMaintenanceItemList.isNotEmpty()
                    ) {
                        Spacer(modifier = Modifier.height(20.dp))
                    }

                    if (upcomingMaintenanceItemList.isNotEmpty()) {
                        MaintenanceItemSection(
                            title = "Upcoming",
                            maintenanceList = upcomingMaintenanceItemList,
                            onMaintenanceDetailsClick = onMaintenanceDetailsClick,
                            preferredDistanceUnit = preferredDistanceUnit
                        )
                    }
                }

                MaintenanceFilter.UPCOMING -> {
                    MaintenanceItemSection(
                        title = "Upcoming",
                        maintenanceList = upcomingMaintenanceItemList,
                        onMaintenanceDetailsClick = onMaintenanceDetailsClick,
                        preferredDistanceUnit = preferredDistanceUnit
                    )
                }

                MaintenanceFilter.OVERDUE -> {
                    MaintenanceItemSection(
                        title = "Overdue",
                        maintenanceList = overdueMaintenanceItemList,
                        onMaintenanceDetailsClick = onMaintenanceDetailsClick,
                        preferredDistanceUnit = preferredDistanceUnit
                    )
                }
            }
        }
    }
}
