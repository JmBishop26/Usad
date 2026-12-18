package dev.jmbishop.usad.features.maintenance.ui.util

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import dev.jmbishop.usad.core.ui.LocalUsadColors
import dev.jmbishop.usad.features.maintenance.ui.enums.MaintenanceStatus
import dev.jmbishop.usad.features.maintenance.ui.enums.MaintenanceStatus.DUE
import dev.jmbishop.usad.features.maintenance.ui.enums.MaintenanceStatus.OVERDUE
import dev.jmbishop.usad.features.maintenance.ui.enums.MaintenanceStatus.UPCOMING


@Composable
fun MaintenanceStatus.getColors(): Pair<Color, Color> {
    val colors = LocalUsadColors.current

    return when (this) {
        UPCOMING -> colors.success to colors.successContainer
        DUE -> colors.warning to colors.warningContainer
        OVERDUE -> colors.error to colors.errorContainer
    }
}