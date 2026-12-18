package dev.jmbishop.usad.features.trip.manual.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import dev.jmbishop.usad.core.ui.components.UsadButton
import dev.jmbishop.usad.core.ui.components.UsadInfoBanner
import dev.jmbishop.usad.core.ui.components.UsadOutlinedTextField
import dev.jmbishop.usad.features.trip.manual.ui.state.AddTripUIState
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit
import org.jetbrains.compose.resources.painterResource
import usad.shared.generated.resources.Res
import usad.shared.generated.resources.odometer

@Composable
fun AddTripComponent(
    modifier: Modifier = Modifier,
    vehicleId: Long,
    onDistanceTraveledChange: (String) -> Unit,
    onNotesChange: (String) -> Unit,
    onSaveButtonClick: () -> Unit,
    preferredDistanceUnit: DistanceUnit,
    state: AddTripUIState,
) {

    Column(
        modifier = modifier
            .fillMaxSize()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {

        Column(
            modifier = Modifier.fillMaxSize().weight(1f)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(Res.drawable.odometer),
                    contentDescription = "Odometer Icon",
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 200.dp),
                    contentScale = ContentScale.Fit
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "Add a trip made outside this app",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold
                )
            )

            Spacer(modifier = Modifier.height(32.dp))

            UsadOutlinedTextField(
                value = state.distanceTraveled,
                onValueChange = onDistanceTraveledChange,
                placeholder = "e.g. 1000, 500, 50, 1",
                label = "Distance Traveled",
                trailingIcon = {
                    Text(text = preferredDistanceUnit.name, fontWeight = FontWeight.Bold)
                },
                required = true,
                supportingText = state.distanceTraveledError,
                isError = state.distanceTraveledError != null
            )

            UsadOutlinedTextField(
                value = state.notes,
                onValueChange = onNotesChange,
                placeholder = "e.g. City ride, Practice driving, Philippine loop",
                label = "Notes",
                supportingText = state.notesError,
                isError = state.notesError != null,
                maxLength = 70
            )

            Spacer(modifier = Modifier.height(48.dp))

            UsadInfoBanner(
                message = "The distance you enter will be added to your vehicle's current odometer reading."
            )
        }

        UsadButton(
            modifier = Modifier.fillMaxWidth(),
            text = "Save",
            onClick = onSaveButtonClick,
        )
    }

}