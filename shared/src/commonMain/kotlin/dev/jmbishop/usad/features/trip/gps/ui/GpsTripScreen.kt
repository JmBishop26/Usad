package dev.jmbishop.usad.features.trip.gps.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.jmbishop.usad.core.ui.components.UsadButton
import dev.jmbishop.usad.core.ui.components.UsadButtonColor
import dev.jmbishop.usad.core.ui.components.UsadButtonType
import dev.jmbishop.usad.features.trip.gps.ui.component.GpsTripComponent
import dev.jmbishop.usad.features.trip.gps.ui.state.GpsTripSummaryNavigationData
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun GpsTripScreen(
    modifier: Modifier,
    backRequestToken: Int,
    onBackConfirmed: () -> Unit,
    onTripEndConfirmed: (GpsTripSummaryNavigationData) -> Unit = {},
) {
    val viewModel: GpsTripViewModel = koinViewModel()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var lastHandledBackRequestToken by remember { mutableIntStateOf(backRequestToken) }

    LaunchedEffect(uiState.pendingSummaryNavigationData) {
        uiState.pendingSummaryNavigationData?.let { summaryData ->
            onTripEndConfirmed(summaryData)
            viewModel.onSummaryNavigationHandled()
        }
    }

    LaunchedEffect(backRequestToken) {
        if (backRequestToken > lastHandledBackRequestToken) {
            lastHandledBackRequestToken = backRequestToken
            viewModel.onBackRequested()
        }
    }

    LaunchedEffect(uiState.pendingBackNavigation) {
        if (uiState.pendingBackNavigation) {
            onBackConfirmed()
            viewModel.onBackNavigationHandled()
        }
    }

    GpsTripComponent(
        modifier = modifier,
        state = uiState,
        onStartTripClick = viewModel::onStartTripTracking,
        onPauseResumeClick = viewModel::onPauseResumeTracking,
        onEndTripClick = viewModel::onEndTripRequested,
    )

    if (uiState.showEndTripConfirmation) {
        Dialog(
            onDismissRequest = viewModel::dismissEndTripConfirmation,
            properties = DialogProperties(
                usePlatformDefaultWidth = false,
                dismissOnBackPress = true,
                dismissOnClickOutside = true
            )
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.55f))
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null
                        ) {
                            viewModel.dismissEndTripConfirmation()
                        }
                )

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp),
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.surface,
                    tonalElevation = 6.dp
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "End Trip",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "Are you sure you want to end this trip?",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            UsadButton(
                                text = "Cancel",
                                onClick = viewModel::dismissEndTripConfirmation,
                                type = UsadButtonType.OUTLINED,
                                modifier = Modifier.weight(1f)
                            )

                            UsadButton(
                                text = "End",
                                onClick = {
                                    viewModel.confirmEndTrip()
                                },
                                color = UsadButtonColor.ERROR,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }
        }
    }

    if (uiState.showBackNavigationConfirmation) {
        Dialog(
            onDismissRequest = viewModel::dismissBackNavigationConfirmation,
            properties = DialogProperties(
                usePlatformDefaultWidth = false,
                dismissOnBackPress = true,
                dismissOnClickOutside = true
            )
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.55f))
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null
                        ) {
                            viewModel.dismissBackNavigationConfirmation()
                        }
                )

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp),
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.surface,
                    tonalElevation = 6.dp
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "Leave GPS Tracking?",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "Your trip is still in progress. Going back now will discard this active GPS tracking session.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            UsadButton(
                                text = "Stay",
                                onClick = viewModel::dismissBackNavigationConfirmation,
                                type = UsadButtonType.OUTLINED,
                                modifier = Modifier.weight(1f)
                            )

                            UsadButton(
                                text = "Leave",
                                onClick = viewModel::confirmBackNavigation,
                                color = UsadButtonColor.ERROR,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }
        }
    }
}
