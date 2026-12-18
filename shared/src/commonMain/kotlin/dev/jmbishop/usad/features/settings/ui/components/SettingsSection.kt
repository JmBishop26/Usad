package dev.jmbishop.usad.features.settings.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import dev.jmbishop.usad.core.ui.components.UsadCard


@Composable
fun SettingsSection(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )

        UsadCard(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                content = content
            )
        }
    }
}

//@Composable
//fun SettingsSection(
//){
//
//    var showDistanceUnitDialog by remember { mutableStateOf(false) }
//
//    Column(
//        modifier = Modifier.fillMaxWidth(),
//        verticalArrangement = Arrangement.spacedBy(12.dp)
//    ) {
//        Text(
//            text = "Preferences",
//            style = MaterialTheme.typography.titleMedium,
//            fontWeight = FontWeight.Bold
//        )
//
//        UsadCard(
//            modifier = Modifier.fillMaxWidth()
//        ) {
//            BoxWithConstraints(
//                modifier = Modifier.fillMaxWidth()
//            ) {
//                val iconSize = maxWidth * 0.12f
//
//                Row(
//                    modifier = Modifier.fillMaxWidth()
//                        .clickable {
//                            showDistanceUnitDialog = true
//                        }
//                        .padding(16.dp),
//                    verticalAlignment = Alignment.CenterVertically,
//                    horizontalArrangement = Arrangement.spacedBy(12.dp)
//                ) {
//                    Icon(
//                        imageVector = Icons.Default.Speed,
//                        contentDescription = null,
//                        tint = MaterialTheme.colorScheme.primary,
//                        modifier = Modifier.size(iconSize)
//                    )
//
//                    Column(
//                        modifier = Modifier.weight(1f),
//                        verticalArrangement = Arrangement.spacedBy(4.dp)
//                    ) {
//                        Text(
//                            text = "Distance Unit",
//                            style = MaterialTheme.typography.bodyMedium,
//                            fontWeight = FontWeight.Medium
//                        )
//
//                        Text(
//                            text = "Choose your preferred distance unit",
//                            style = MaterialTheme.typography.labelMedium,
//                            color = MaterialTheme.colorScheme.onSurfaceVariant
//                        )
//                    }
//
//                    Text(
//                        text = DistanceUnit.KM.name,
//                        style = MaterialTheme.typography.bodyMedium.copy(
//                            fontWeight = FontWeight.Bold
//                        ),
//                        color = MaterialTheme.colorScheme.primary
//                    )
//
//                    Icon(
//                        imageVector = Icons.Default.ChevronRight,
//                        contentDescription = null,
//                        tint = MaterialTheme.colorScheme.onSurfaceVariant
//                    )
//                }
//            }
//        }
//    }
//
//    if (showDistanceUnitDialog) {
//        DistanceUnitDialog(
//            selectedUnit = DistanceUnit.KM,
//            onDismiss = {
//                showDistanceUnitDialog = false
//            },
//            onUnitSelected = { unit ->
//                showDistanceUnitDialog = false
//            }
//        )
//    }
//}
