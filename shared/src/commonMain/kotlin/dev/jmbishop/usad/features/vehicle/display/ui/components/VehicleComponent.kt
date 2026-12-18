package dev.jmbishop.usad.features.vehicle.display.ui.components


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import dev.jmbishop.usad.core.common.util.DateTimeFormats
import dev.jmbishop.usad.core.common.util.format
import dev.jmbishop.usad.core.common.util.toFormattedDistanceWithConversion
import dev.jmbishop.usad.features.vehicle.display.ui.state.VehicleUIState

@Composable
fun VehicleComponent(
    modifier: Modifier,
    state: VehicleUIState.Success,
    onAddVehicleClick: () -> Unit
) {
    val preferredDistanceUnit = state.preferredDistanceUnit

    Column(
        modifier = modifier.padding(16.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Column(
                modifier = Modifier.weight(1f),
            ) {
                Text(
                    text = "Your Garage",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold
                    ),
                )

                Text(
                    text = "All your vehicles in one place.",
                    style = MaterialTheme.typography.labelMedium
                )
            }

            IconButton(
                onClick = onAddVehicleClick,
                colors = IconButtonDefaults.iconButtonColors(
                    containerColor = MaterialTheme.colorScheme.outlineVariant
                )
            ) {
                Icon(imageVector = Icons.Default.Add, contentDescription = "Add Vehicle")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(
                items = state.vehicleModelList,
                key = { it.id }
            ) { vehicle ->

                VehicleItemCard(
                    vehicleName = vehicle.vehicleName,
                    vehicleType = vehicle.vehicleType.type,
                    odometerReading = vehicle.odometerInMeter.toFormattedDistanceWithConversion(
                        preferredDistanceUnit
                    ),
                    lastTripDate = vehicle.createdAt.format(DateTimeFormats.SHORT_DATE),
                    vehicleIcon = vehicle.vehicleType.type.icon,
                    onClick = {}
                )
            }
        }

    }

}

