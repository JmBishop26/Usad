package dev.jmbishop.usad.features.maintenance.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import dev.jmbishop.usad.core.common.util.toTitleCase
import dev.jmbishop.usad.core.ui.components.ExpandableListComponent
import dev.jmbishop.usad.features.maintenance.domain.model.MaintenanceItemModel
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit

@Composable
fun MaintenanceItemSection(
    title: String,
    maintenanceList: List<MaintenanceItemModel>,
    onMaintenanceDetailsClick: (Long) -> Unit,
    preferredDistanceUnit: DistanceUnit,
) {
    if (maintenanceList.isEmpty()) return

    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = title.toTitleCase(),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        ExpandableListComponent(
            items = maintenanceList
        ) { maintenance, _, _ ->
            MaintenanceItemCard(
                maintenanceItemModel = maintenance,
                modifier = Modifier.fillMaxWidth(),
                preferredDistanceUnit = preferredDistanceUnit,
                onClick = {
                    onMaintenanceDetailsClick(maintenance.id)
                }
            )
        }
    }
}