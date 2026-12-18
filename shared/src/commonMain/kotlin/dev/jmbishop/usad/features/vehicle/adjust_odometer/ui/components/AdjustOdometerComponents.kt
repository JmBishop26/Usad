package dev.jmbishop.usad.features.vehicle.adjust_odometer.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import dev.jmbishop.usad.core.common.util.toFormattedDistance
import dev.jmbishop.usad.core.ui.components.UsadButton
import dev.jmbishop.usad.core.ui.components.UsadErrorScreen
import dev.jmbishop.usad.core.ui.components.UsadInfoBanner
import dev.jmbishop.usad.core.ui.components.UsadLoadingScreen
import dev.jmbishop.usad.core.ui.components.UsadOutlinedTextField
import dev.jmbishop.usad.features.vehicle.adjust_odometer.ui.state.AdjustOdometerData
import dev.jmbishop.usad.features.vehicle.adjust_odometer.ui.state.AdjustOdometerUIState
import org.jetbrains.compose.resources.painterResource
import usad.shared.generated.resources.Res
import usad.shared.generated.resources.odometer

@Composable
fun AdjustOdometerComponent(
    modifier: Modifier,
    uiState: AdjustOdometerUIState,
    onRetryDataLoad: () -> Unit,
    onOdometerChange: (String) -> Unit,
    onSaveClick: () -> Unit
) {

    when (val data = uiState.data) {
        AdjustOdometerData.Loading -> UsadLoadingScreen()


        is AdjustOdometerData.Error -> UsadErrorScreen(
            onRetry = onRetryDataLoad,
            message = data.message
        )

        is AdjustOdometerData.Success -> {
            val currentOdometerReading = data.currentOdometerReading
            val preferredDistanceUnit = data.preferredDistanceUnit
            Column(
                modifier = modifier.fillMaxSize().verticalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {

                Column(
                    modifier = Modifier.fillMaxSize().weight(1f)
                ) {
                    Box(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp),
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
                        text = "Adjust app odometer based on your physical reading",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold
                        )
                    )

                    Spacer(modifier = Modifier.height(32.dp))

                    UsadOutlinedTextField(
                        value = uiState.odometerReading,
                        onValueChange = onOdometerChange,
                        placeholder = "e.g. 1000, 500, 50, 1",
                        label = "Physical Odometer Reading",
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number
                        ),
                        trailingIcon = {
                            Text(text = preferredDistanceUnit.name, fontWeight = FontWeight.Bold)
                        },
                        required = true,
                        supportingText = uiState.odometerReadingError,
                        isError = uiState.odometerReadingError != null
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Current App Odometer",
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = currentOdometerReading.toFormattedDistance(
                            preferredDistanceUnit
                        ),
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontWeight = FontWeight.Bold
                        )
                    )

                    Spacer(modifier = Modifier.height(48.dp))

                    UsadInfoBanner(
                        message = "The odometer value you enter will replace the current odometer in this app."
                    )
                }

                UsadButton(
                    modifier = Modifier.fillMaxWidth(),
                    text = "Save",
                    onClick = onSaveClick,
                    enabled = uiState.isAdjustOdometerStateValid
                )
            }
        }
    }
}