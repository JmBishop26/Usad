package dev.jmbishop.usad.features.trip.display.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import dev.jmbishop.usad.core.common.util.meterToUnit
import dev.jmbishop.usad.core.ui.components.UsadCard
import dev.jmbishop.usad.core.ui.components.UsadChip
import dev.jmbishop.usad.features.trip.domain.enums.TripTrackingType
import dev.jmbishop.usad.features.trip.domain.model.TripModel
import dev.jmbishop.usad.features.trip.utils.formatAverageSpeed
import dev.jmbishop.usad.features.trip.utils.formatDuration
import dev.jmbishop.usad.features.trip.utils.formatTripDateTime
import dev.jmbishop.usad.features.trip.utils.getColors
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit

@Composable
fun TripCard(
    trip: TripModel,
    preferredDistanceUnit: DistanceUnit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val trackingType = trip.trackingType

    val (contentColor, containerColor) = trackingType.getColors()

    UsadCard(
        modifier = modifier
            .fillMaxWidth()
//            .clickable(onClick = onClick),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Tracking type and navigation
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                UsadChip(
                    text = if (trackingType == TripTrackingType.GPS) "GPS" else trackingType.name,
                    containerColor = containerColor,
                    contentColor = contentColor
                )

                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                    contentDescription = "View trip details",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Date and time
            Text(
                text = formatTripDateTime(
                    startedAt = trip.startedAt,
                    endedAt = trip.endedAt,
                    tripTrackingType = trackingType
                ),
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.Bold
                ),

            )

            HorizontalDivider(
                color = MaterialTheme.colorScheme.outlineVariant
            )

            // Trip metrics
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                TripMetric(
                    value = "${trip.distanceInMeters.meterToUnit(preferredDistanceUnit)} ${preferredDistanceUnit.name.lowercase()}",
                    label = "Distance",
                    modifier = Modifier.weight(1f)
                )

                VerticalDivider(
                    modifier = Modifier.height(44.dp),
                    color = MaterialTheme.colorScheme.outlineVariant
                )

                TripMetric(
                    value = formatDuration(
                        trip.startedAt,
                        trip.endedAt,
                        trip.status,
                        trackingType
                    ),
                    label = "Duration",
                    modifier = Modifier.weight(1f)
                )

                VerticalDivider(
                    modifier = Modifier.height(44.dp),
                    color = MaterialTheme.colorScheme.outlineVariant
                )

                TripMetric(
                    value = trip.averageSpeedMps.formatAverageSpeed(
                        preferredDistanceUnit,
                        trackingType
                    ),
                    label = "Avg. Speed",
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}