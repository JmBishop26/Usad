package dev.jmbishop.usad.features.maintenance.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import dev.jmbishop.usad.core.common.util.toTitleCase
import dev.jmbishop.usad.core.ui.components.DistanceProgressIndicator
import dev.jmbishop.usad.core.ui.components.UsadCard
import dev.jmbishop.usad.core.ui.components.UsadChip
import dev.jmbishop.usad.features.maintenance.domain.model.MaintenanceItemModel
import dev.jmbishop.usad.features.maintenance.ui.enums.MaintenanceStatus
import dev.jmbishop.usad.features.maintenance.ui.util.getColors
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit

@Composable
fun MaintenanceItemCard(
    maintenanceItemModel: MaintenanceItemModel,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    preferredDistanceUnit: DistanceUnit,
) {
    val (contentColor, containerColor) = maintenanceItemModel.status.getColors()

    UsadCard(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Maintenance name and status
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = maintenanceItemModel.name.toTitleCase(),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )

                UsadChip(
                    text = maintenanceItemModel.status.name,
                    containerColor = containerColor,
                    contentColor = contentColor
                )
            }

            // Progress
            Column(
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Progress",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Text(
                        text = "${(maintenanceItemModel.progressPercentage * 100).toInt()}%",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                DistanceProgressIndicator(
                    progress = maintenanceItemModel.progressPercentage,
                    height = 4.dp
                )
            }

            // Distance information
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = if (maintenanceItemModel.status == MaintenanceStatus.OVERDUE) {
                        "Overdue by"
                    } else {
                        "Remaining distance"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Text(
                    text = if (maintenanceItemModel.status == MaintenanceStatus.OVERDUE) {
                        "${maintenanceItemModel.overdueDistance} ${preferredDistanceUnit.name.lowercase()}"
                    } else {
                        "${maintenanceItemModel.remainingDistance} ${preferredDistanceUnit.name.lowercase()}"
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}