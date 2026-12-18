package dev.jmbishop.usad.features.maintenance.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.jmbishop.usad.core.common.util.DateTimeFormats
import dev.jmbishop.usad.core.common.util.format
import dev.jmbishop.usad.core.common.util.toFormattedDistanceWithConversion
import dev.jmbishop.usad.core.ui.components.UsadButton
import dev.jmbishop.usad.core.ui.components.UsadButtonColor
import dev.jmbishop.usad.core.ui.components.UsadButtonType
import dev.jmbishop.usad.core.ui.components.UsadElevatedCard
import dev.jmbishop.usad.features.dashboard.ui.components.MaintenanceProgressItem
import dev.jmbishop.usad.features.maintenance.domain.model.MaintenanceItemModel
import dev.jmbishop.usad.features.maintenance.ui.state.MaintenanceDetailsUIState

@Composable
fun MaintenanceDetailsComponent(
    modifier: Modifier,
    state: MaintenanceDetailsUIState.Success,
    onExecuteMaintenanceClick: (MaintenanceItemModel, Long) -> Unit,
    onDeleteMaintenanceClick: () -> Unit,
    testNotificationSending: () -> Unit,
) {
    val itemModel = state.maintenanceItemModel
    val preferredDistanceUnit = state.preferredDistanceUnit

    val maintenanceRecords = state.maintenanceWithRecordModel.records
    val latestRecord = maintenanceRecords.firstOrNull()
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        UsadElevatedCard {
            Column(
                modifier = Modifier.fillMaxWidth()
                    .padding(16.dp)
            ) {
                MaintenanceProgressItem(
                    maintenanceItemModel = itemModel,
                    preferredDistanceUnit = preferredDistanceUnit
                )
            }

            latestRecord?.let { record ->
                Column(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)
                        .padding(bottom = 16.dp)
                ) {

                    Text(
                        text = "Last Maintained: ${record.performedAt.format(DateTimeFormats.SHORT_DATE_TIME)}",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Last Maintained Odometer Reading: ${
                            record.odometerInMeters.toFormattedDistanceWithConversion(
                                preferredDistanceUnit
                            )
                        }",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        UsadButton(
            modifier = Modifier.fillMaxWidth(),
            text = "Execute Maintenance",
            onClick = { onExecuteMaintenanceClick(itemModel, state.currentOdometer) }
        )

        Spacer(modifier = Modifier.height(12.dp))

        UsadButton(
            modifier = Modifier.fillMaxWidth(),
            text = "Delete Maintenance",
            onClick = onDeleteMaintenanceClick,
            type = UsadButtonType.OUTLINED,
            color = UsadButtonColor.ERROR
        )

        Spacer(modifier = Modifier.height(16.dp))

        MaintenanceHistorySection(
            records = state.maintenanceWithRecordModel.records,
            preferredDistanceUnit = state.preferredDistanceUnit
        )
    }
}