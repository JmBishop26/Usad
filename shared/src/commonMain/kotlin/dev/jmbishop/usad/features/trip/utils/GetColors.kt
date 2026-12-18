package dev.jmbishop.usad.features.trip.utils

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import dev.jmbishop.usad.core.ui.LocalUsadColors
import dev.jmbishop.usad.features.trip.domain.enums.TripTrackingType
import dev.jmbishop.usad.features.trip.domain.enums.TripTrackingType.GPS
import dev.jmbishop.usad.features.trip.domain.enums.TripTrackingType.MANUAL

@Composable
fun TripTrackingType.getColors(): Pair<Color, Color> {
    val colors = LocalUsadColors.current

    return when (this) {
        GPS -> colors.info to colors.infoContainer
        MANUAL -> colors.success to colors.successContainer
    }
}