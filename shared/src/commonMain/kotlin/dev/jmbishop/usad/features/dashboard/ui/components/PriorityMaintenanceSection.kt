package dev.jmbishop.usad.features.dashboard.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.TaskAlt
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import dev.jmbishop.usad.core.ui.components.UsadButton
import dev.jmbishop.usad.features.maintenance.domain.model.MaintenanceItemModel
import dev.jmbishop.usad.features.maintenance.ui.state.ExecuteMaintenanceUIState
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit


@Composable
fun PriorityMaintenanceSection(
    columnSectionModifier: Modifier,
    overdueMaintenanceItemModels: List<MaintenanceItemModel>,
    preferredDistanceUnit: DistanceUnit,
    onExecuteMaintenanceClick: (ExecuteMaintenanceUIState) -> Unit
) {
    Column(
        modifier = columnSectionModifier
    ) {
        if (overdueMaintenanceItemModels.isEmpty()) {
            Column {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.TaskAlt,
                        contentDescription = "Checked Circle",
                        tint = MaterialTheme.colorScheme.tertiary
                    )

                    Text(
                        text = "You're doing great!",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.Bold,
                        )
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "No overdue maintenance. Keep up the good work!",
                    style = MaterialTheme.typography.labelMedium.copy(
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                )
            }


        } else {
            Text(
                text = "OVERDUE MAINTENANCE",
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = FontWeight(900),
                )
            )

            Spacer(modifier = Modifier.height(8.dp))

            overdueMaintenanceItemModels.forEachIndexed { index, maintenanceItem ->
                OverdueMaintenanceItem(
                    maintenanceItemModel = maintenanceItem,
                    preferredDistanceUnit = preferredDistanceUnit,
                    onExecuteMaintenanceClick = onExecuteMaintenanceClick
                )

                if (index != overdueMaintenanceItemModels.lastIndex) {
                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 16.dp)
                    )
                }
            }
        }
    }
}


@Composable
fun OverdueMaintenanceItem(
    maintenanceItemModel: MaintenanceItemModel,
    preferredDistanceUnit: DistanceUnit,
    onExecuteMaintenanceClick: (ExecuteMaintenanceUIState) -> Unit
) {
    MaintenanceProgressItem(
        maintenanceItemModel = maintenanceItemModel,
        preferredDistanceUnit = preferredDistanceUnit,
        bottomAction = {
            UsadButton(
                text = "Execute Maintenance",
                onClick = {
                    onExecuteMaintenanceClick(
                        ExecuteMaintenanceUIState(
                            selectedMaintenance = maintenanceItemModel,
                        )
                    )
                },
                modifier = Modifier.fillMaxWidth()
            )
        }
    )
}