package dev.jmbishop.usad.features.trip.gps.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Circle
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.jmbishop.usad.core.ui.LocalUsadColors
import dev.jmbishop.usad.core.ui.components.UsadButton
import dev.jmbishop.usad.core.ui.components.UsadButtonColor
import dev.jmbishop.usad.core.ui.components.UsadButtonType
import dev.jmbishop.usad.core.ui.components.UsadCard
import dev.jmbishop.usad.core.ui.components.UsadChip
import dev.jmbishop.usad.core.ui.components.UsadInfoBanner
import dev.jmbishop.usad.core.ui.enums.InfoBannerType
import dev.jmbishop.usad.features.trip.gps.ui.state.GpsTripUIState

@Composable
fun GpsTripComponent(
    modifier: Modifier,
    state: GpsTripUIState,
    onStartTripClick: () -> Unit,
    onPauseResumeClick: () -> Unit,
    onEndTripClick: () -> Unit
) {
    val colors = LocalUsadColors.current
    val isPaused = state.isPaused
    val isTripStarted = state.isTripStarted

    BoxWithConstraints(
        modifier = modifier.fillMaxSize()
    ) {
        val iconSize = (maxWidth * 0.075f).coerceIn(32.dp, 48.dp)
        val distanceIconSize = (maxWidth * 0.3f).coerceIn(36.dp, 56.dp)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            UsadChip(
                text = when {
                    !isTripStarted -> "Ready to Start"
                    isPaused -> "GPS Paused"
                    else -> "GPS Active"
                },
                containerColor = when {
                    !isTripStarted -> MaterialTheme.colorScheme.outlineVariant
                    isPaused -> colors.warningContainer
                    else -> colors.successContainer
                },
                contentColor = when {
                    !isTripStarted -> MaterialTheme.colorScheme.onSurfaceVariant
                    isPaused -> colors.warning
                    else -> colors.success
                },
                modifier = Modifier.padding(16.dp),
                textStyle = MaterialTheme.typography.bodySmall,
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Circle,
                        contentDescription = null,
                        modifier = Modifier.size(12.dp),
                        tint = when {
                            !isTripStarted -> MaterialTheme.colorScheme.onSurfaceVariant
                            isPaused -> colors.warning
                            else -> colors.success
                        }
                    )
                }
            )

            state.errorMessage?.let { message ->
                UsadInfoBanner(
                    message = message,
                    type = InfoBannerType.WARNING
                )
                Spacer(modifier = Modifier.height(12.dp))
            }

            Spacer(modifier = Modifier.height(8.dp))

            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    imageVector = Icons.Default.LocationOn,
                    contentDescription = null,
                    modifier = Modifier.size(distanceIconSize),
                    tint = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = state.distanceLabel,
                    style = MaterialTheme.typography.displaySmall.copy(
                        fontWeight = FontWeight.Black
                    )
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Distance",
                    style = MaterialTheme.typography.bodyLarge.copy(
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontWeight = FontWeight.Bold
                    )
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                GpsTripMetricCard(
                    value = state.durationLabel,
                    label = "Duration",
                    icon = Icons.Default.AccessTime,
                    iconSize = iconSize,
                    modifier = Modifier.weight(1f)
                )

                GpsTripMetricCard(
                    value = state.currentSpeedLabel,
                    label = "Current Speed",
                    icon = Icons.Default.Speed,
                    iconSize = iconSize,
                    modifier = Modifier.weight(1f)
                )
            }

            HorizontalDivider(
                modifier = Modifier.padding(vertical = 16.dp)
            )

            if (!isTripStarted) {
                UsadButton(
                    text = "Start Trip",
                    onClick = onStartTripClick,
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.PlayArrow,
                            contentDescription = null,
                        )
                    }
                )
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    UsadButton(
                        text = if (isPaused) "Resume" else "Pause",
                        onClick = onPauseResumeClick,
                        type = UsadButtonType.OUTLINED,
                        modifier = Modifier.weight(1f),
                        leadingIcon = {
                            Icon(
                                imageVector = if (isPaused) Icons.Default.PlayArrow else Icons.Default.Pause,
                                contentDescription = null,
                            )
                        }
                    )

                    UsadButton(
                        text = "End",
                        onClick = onEndTripClick,
                        color = UsadButtonColor.ERROR,
                        modifier = Modifier.weight(1f),
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Stop,
                                contentDescription = null,
                            )
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            UsadCard(
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.CalendarToday,
                        contentDescription = null,
                        modifier = Modifier.size(24.dp),
                        tint = MaterialTheme.colorScheme.primary
                    )

                    Column(
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "Started on",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Text(
                            text = state.startedAtDate,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun GpsTripMetricCard(
    value: String,
    label: String,
    icon: ImageVector,
    iconSize: Dp,
    modifier: Modifier = Modifier,
) {
    UsadCard(
        modifier = modifier
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(iconSize),
                tint = MaterialTheme.colorScheme.primary
            )

            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold
                )
            )

            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )
        }
    }
}