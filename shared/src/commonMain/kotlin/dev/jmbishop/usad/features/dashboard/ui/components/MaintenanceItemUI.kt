package dev.jmbishop.usad.features.dashboard.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import dev.jmbishop.usad.core.common.util.toFormattedDistance
import dev.jmbishop.usad.core.common.util.toFormattedNumber
import dev.jmbishop.usad.core.common.util.toTitleCase
import dev.jmbishop.usad.core.ui.components.DistanceProgressIndicator
import dev.jmbishop.usad.core.ui.components.UsadChip
import dev.jmbishop.usad.features.maintenance.domain.model.MaintenanceItemModel
import dev.jmbishop.usad.features.maintenance.ui.enums.MaintenanceStatus
import dev.jmbishop.usad.features.maintenance.ui.util.getColors
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit

@Composable
fun MaintenanceProgressItem(
    maintenanceItemModel: MaintenanceItemModel,
    preferredDistanceUnit: DistanceUnit,
    bottomAction: @Composable (() -> Unit)? = null,
) {
    val status = maintenanceItemModel.status
    val (contentColor, containerColor) = status.getColors()

    val trailingText = when (status) {
        MaintenanceStatus.DUE -> "Maintenance due"

        MaintenanceStatus.OVERDUE ->
            "${maintenanceItemModel.overdueDistance.toFormattedDistance(preferredDistanceUnit)} overdue"

        MaintenanceStatus.UPCOMING ->
            "${maintenanceItemModel.remainingDistance.toFormattedDistance(preferredDistanceUnit)} remaining"
    }

    val trailingTextColor = when (status) {
        MaintenanceStatus.DUE -> MaterialTheme.colorScheme.error
        MaintenanceStatus.OVERDUE -> MaterialTheme.colorScheme.error
        MaintenanceStatus.UPCOMING -> MaterialTheme.colorScheme.onSurfaceVariant
    }

    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = maintenanceItemModel.name.toTitleCase(),
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = FontWeight.Bold
                )
            )

            UsadChip(
                text = status.name,
                contentColor = contentColor,
                containerColor = containerColor,
                isBordered = true
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = buildAnnotatedString {
                withStyle(
                    MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    ).toSpanStyle()
                ) {
                    append(maintenanceItemModel.usedDistance.toFormattedNumber())
                }

                withStyle(
                    MaterialTheme.typography.titleSmall.copy(
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    ).toSpanStyle()
                ) {
                    append(
                        " / ${
                            maintenanceItemModel.interval.toFormattedDistance(
                                preferredDistanceUnit
                            )
                        }"
                    )
                }
            }
        )

        Spacer(modifier = Modifier.height(8.dp))

        DistanceProgressIndicator(
            progress = maintenanceItemModel.progressPercentage
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "${(maintenanceItemModel.progressPercentage * 100).toInt()}% consumed",
                style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )

            Text(
                text = trailingText,
                style = MaterialTheme.typography.labelSmall.copy(
                    color = trailingTextColor,
                    fontWeight = FontWeight.SemiBold
                )
            )
        }

        if (bottomAction != null) {
            Spacer(modifier = Modifier.height(4.dp))
            bottomAction()
        }
    }
}