package dev.jmbishop.usad.core.ui.components.topbar

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import dev.jmbishop.usad.core.ui.components.UsadButton
import dev.jmbishop.usad.core.ui.components.UsadButtonType
import dev.jmbishop.usad.core.ui.state.DashboardTopBarState
import dev.jmbishop.usad.features.vehicle.util.getColors


@Composable
fun DashboardTopBar(
    dashboardTopBarState: DashboardTopBarState
) {
    var expanded by remember { mutableStateOf(false) }

    val vehicleName = dashboardTopBarState.selectedVehicleName
    val vehicleId = dashboardTopBarState.selectedVehicleId
    val vehicleType = dashboardTopBarState.selectedVehicleType

    val (contentColor, containerColor) = vehicleType.getColors()

    val vehicleList = dashboardTopBarState.vehicleList.sortedByDescending {
        it.value == vehicleId.toString()
    }

    TopAppBar(
        modifier = Modifier.shadow(1.dp),

        title = {
            BoxWithConstraints(
                modifier = Modifier.fillMaxWidth()
            ) {
                val vehicleBoxSize = (maxWidth * 0.12f).coerceIn(32.dp, 48.dp)

                Row(
                    modifier = Modifier.clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = { expanded = true }
                    ),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    UsadButton(
                        text = "",
                        type = UsadButtonType.TEXT,
                        onClick = {
                            expanded = true
                        },
                        shape = RectangleShape,
                        contentPadding = PaddingValues(horizontal = 0.dp),
                        showRipple = false
                    ) {
                        // Vehicle Type Icon
                        Box(
                            modifier = Modifier
                                .size(vehicleBoxSize)
                                .clip(RoundedCornerShape(8.dp))
                                .background(containerColor)
                                .border(
                                    width = 1.dp,
                                    color = contentColor,
                                    shape = RoundedCornerShape(8.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = vehicleType.icon,
                                contentDescription = "Vehicle Type Icon",
                                modifier = Modifier.fillMaxSize(0.55f),
                                tint = contentColor
                            )
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        // Vehicle Name
                        Text(
                            text = vehicleName,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        // Dropdown Arrow
                        Icon(
                            imageVector = Icons.Default.ArrowDropDown,
                            contentDescription = "Choose vehicle",
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    DropdownMenu(
                        expanded = expanded,
                        onDismissRequest = {
                            expanded = false
                        },
                        containerColor = MaterialTheme.colorScheme.secondaryContainer
                    ) {
                        vehicleList.forEachIndexed { index, vehicle ->
                            DropdownMenuItem(
                                text = {
                                    Text(vehicle.name)
                                },
                                trailingIcon = {
                                    if (vehicle.value == vehicleId.toString()) {
                                        Icon(
                                            imageVector = Icons.Default.Check,
                                            contentDescription = "Selected",
                                            tint = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                },
                                onClick = {
                                    expanded = false

                                    if (vehicle.value != vehicleId.toString()) {
                                        dashboardTopBarState.onVehicleSelected(
                                            vehicle.value.toLong()
                                        )
                                    }
                                }
                            )

                            if (index == vehicleList.lastIndex) {
                                HorizontalDivider()
                            }
                        }

                        DropdownMenuItem(
                            text = {
                                Text("Add Vehicle")
                            },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Add,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onSurface
                                )
                            },
                            onClick = {
                                expanded = false
                                dashboardTopBarState.navigateToAddVehicle()
                            }
                        )
                    }
                }
            }
        }
    )
}