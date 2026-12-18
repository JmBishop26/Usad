package dev.jmbishop.usad.features.dashboard.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import dev.jmbishop.usad.core.ui.components.UsadElevatedCard
import dev.jmbishop.usad.core.ui.components.UsadTextLink
import dev.jmbishop.usad.features.maintenance.domain.model.MaintenanceItemModel
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit

@Composable
fun MaintenanceCard(
    columnSectionModifier: Modifier,
    maintenanceItemModels: List<MaintenanceItemModel>,
    preferredDistanceUnit: DistanceUnit,
    onSeeAllMaintenanceClick: (Long) -> Unit,
    selectedVehicleId: Long,
) {
    UsadElevatedCard {
        Column(
            modifier = columnSectionModifier
        ) {
            Text(
                text = "UPCOMING MAINTENANCE",
                style = MaterialTheme.typography.bodySmall.copy(
                    fontWeight = FontWeight(900),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )

            Spacer(modifier = Modifier.height(8.dp))

            if (maintenanceItemModels.isEmpty()) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.CheckCircle,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.tertiary
                    )

                    Text(
                        text = "No upcoming maintenance. Your vehicle is all caught up!",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )
                }
            } else {
                maintenanceItemModels.take(3).forEachIndexed { index, maintenanceItem ->
                    UpcomingMaintenanceItem(
                        maintenanceItemModel = maintenanceItem,
                        preferredDistanceUnit = preferredDistanceUnit
                    )

                    if (index != maintenanceItemModels.lastIndex) {
                        Spacer(modifier = Modifier.height(16.dp))
                    } else Spacer(modifier = Modifier.height(8.dp))
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            HorizontalDivider(
                color = MaterialTheme.colorScheme.outlineVariant
            )

            UsadTextLink(
                text = "See all maintenance",
                onClick = { onSeeAllMaintenanceClick(selectedVehicleId) }
            )
        }
    }
}

@Composable
fun UpcomingMaintenanceItem(
    maintenanceItemModel: MaintenanceItemModel,
    preferredDistanceUnit: DistanceUnit
) {
    MaintenanceProgressItem(
        maintenanceItemModel = maintenanceItemModel,
        preferredDistanceUnit = preferredDistanceUnit,
    )
}