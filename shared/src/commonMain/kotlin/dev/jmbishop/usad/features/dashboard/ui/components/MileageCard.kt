package dev.jmbishop.usad.features.dashboard.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import dev.jmbishop.usad.core.common.util.DateTimeFormats
import dev.jmbishop.usad.core.common.util.format
import dev.jmbishop.usad.core.common.util.toFormattedDistance
import dev.jmbishop.usad.core.ui.components.UsadElevatedCard
import dev.jmbishop.usad.features.dashboard.domain.model.MileageCardData
import dev.jmbishop.usad.features.maintenance.ui.state.ExecuteMaintenanceUIState
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit

@Composable
fun MileageCard(
    columnSectionModifier: Modifier,
    mileageCardData: MileageCardData,
    preferredDistanceUnit: DistanceUnit,
    onAdjustOdometerClick: () -> Unit,
    onExecuteMaintenanceClick: (ExecuteMaintenanceUIState) -> Unit
) {
    UsadElevatedCard {
        Column(
            modifier = columnSectionModifier
        ) {
            Text(
                text = "Current Odometer",
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.Bold
                )
            )

            Spacer(modifier = Modifier.height(4.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = mileageCardData.currentOdometer.toFormattedDistance(preferredDistanceUnit),
                    style = MaterialTheme.typography.headlineLarge.copy(
                        fontWeight = FontWeight(900)
                    )
                )

                IconButton(
                    onClick = onAdjustOdometerClick,
                    modifier = Modifier.size(36.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = "Adjust odometer",
                        modifier = Modifier.size(18.dp),
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Last Updated: ${mileageCardData.lastUpdatedAt.format(DateTimeFormats.SHORT_DATE_TIME)}",
                style = MaterialTheme.typography.labelSmall.copy(
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )
        }

        HorizontalDivider(
            color = MaterialTheme.colorScheme.outlineVariant
        )

        PriorityMaintenanceSection(
            columnSectionModifier = columnSectionModifier,
            overdueMaintenanceItemModels = mileageCardData.priorityMaintenanceItemModelList,
            preferredDistanceUnit = preferredDistanceUnit,
            onExecuteMaintenanceClick = {
                onExecuteMaintenanceClick(
                    it.copy(
                        currentOdometer = mileageCardData.currentOdometer
                    )
                )
            }
        )
    }
}