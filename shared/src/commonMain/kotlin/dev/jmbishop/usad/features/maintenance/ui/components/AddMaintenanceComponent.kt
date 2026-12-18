package dev.jmbishop.usad.features.maintenance.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import dev.jmbishop.usad.core.ui.components.UsadButton
import dev.jmbishop.usad.core.ui.components.UsadElevatedCard
import dev.jmbishop.usad.core.ui.components.UsadOutlinedTextField
import dev.jmbishop.usad.features.maintenance.ui.state.MaintenanceItemUIState
import dev.jmbishop.usad.features.vehicle.create.ui.components.reusables.ButtonRow
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit

@Composable
fun AddMaintenanceComponent(
    onBackButtonClick: (() -> Unit)? = null,
    onSaveButtonClick: () -> Unit,
    maintenanceItemStateList: List<MaintenanceItemUIState>,
    onMaintenanceNameChange: (String, String) -> Unit,
    onMaintenanceIntervalChange: (String, String) -> Unit,
    onAddMaintenanceChange: (Boolean) -> Unit,
    onAddMaintenanceItemClick: () -> Unit,
    onDeleteMaintenanceItem: (String) -> Unit,
    enableSetupLater: Boolean = true,
    addMaintenanceLaterState: Boolean = false,
    preferredDistanceUnit: DistanceUnit,
    isFormValid: Boolean = false,
) {
    val scrollState = rememberScrollState()

    LaunchedEffect(maintenanceItemStateList.size) {
        withFrameNanos { }
        scrollState.animateScrollTo(scrollState.maxValue)
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .imePadding()
            .verticalScroll(scrollState)
            .padding(16.dp)
    ) {
        Text(
            text = "Maintenance",
            style = MaterialTheme.typography.titleLarge.copy(
                fontWeight = FontWeight.Bold
            )
        )

        Spacer(Modifier.height(4.dp))

        Text(
            text = "Set up a maintenance schedule now or do it later.",
            style = MaterialTheme.typography.labelSmall,
        )

        Spacer(Modifier.height(16.dp))

        if (enableSetupLater) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "Set up maintenance later",
                    style = MaterialTheme.typography.bodyMedium,
                )

                Checkbox(
                    checked = addMaintenanceLaterState,
                    onCheckedChange = { onAddMaintenanceChange(it) }
                )
            }
        }

        Column(
            modifier = Modifier.weight(1f).fillMaxWidth().verticalScroll(scrollState)
        ) {

            if (!addMaintenanceLaterState) {
                Spacer(modifier = Modifier.height(16.dp))

                maintenanceItemStateList.forEachIndexed { index, item ->
                    val isLastItem = index == maintenanceItemStateList.lastIndex
                    UsadElevatedCard {
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(16.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "Maintenance ${index + 1}",
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.Bold
                                    ),
                                    modifier = Modifier.weight(1f)
                                )
                                IconButton(onClick = { onDeleteMaintenanceItem(item.id) }) {
                                    Icon(
                                        imageVector = Icons.Default.Delete,
                                        contentDescription = "Delete Item $index",
                                    )
                                }
                            }
                            UsadOutlinedTextField(
                                value = item.name,
                                onValueChange = { onMaintenanceNameChange(item.id, it) },
                                label = "Item Name",
                                required = true,
                            )

                            UsadOutlinedTextField(
                                value = item.interval,
                                onValueChange = { onMaintenanceIntervalChange(item.id, it) },
                                required = true,
                                placeholder = "e.g. 12345, 11111, 500, 600",
                                label = "Interval",
                                keyboardOptions = KeyboardOptions(
                                    keyboardType = KeyboardType.Number
                                ),
                                trailingIcon = {
                                    Text(
                                        text = preferredDistanceUnit.name,
                                        fontWeight = FontWeight.Bold,
                                    )
                                }
                            )
                        }
                    }

                    if (isLastItem) {
                        Spacer(modifier = Modifier.height(24.dp))
                    } else {
                        Spacer(modifier = Modifier.height(16.dp))
                    }

                }

                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    UsadButton(
                        textStyle = MaterialTheme.typography.labelLarge,
                        contentPadding = PaddingValues(
                            horizontal = 16.dp,
                            vertical = 4.dp
                        ),
                        text = "Add",
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Add,
                                contentDescription = "Add Maintenance"
                            )
                        },
                        onClick = onAddMaintenanceItemClick,
                        enabled = maintenanceItemStateList.size < 5
                    )
                }
            }

        }

        Spacer(modifier = Modifier.height(16.dp))

        ButtonRow(
            onBackButtonClick = onBackButtonClick,
            onContinueButtonClick = onSaveButtonClick,
            continueButtonText = "Save",
            isContinueButtonEnabled = isFormValid,
        )
    }
}