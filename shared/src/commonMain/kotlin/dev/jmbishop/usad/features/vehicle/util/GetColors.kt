package dev.jmbishop.usad.features.vehicle.util

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import dev.jmbishop.usad.core.ui.LocalUsadColors
import dev.jmbishop.usad.features.vehicle.domain.enums.VehicleType

@Composable
fun VehicleType.getColors(): Pair<Color, Color> {
    val usadColors = LocalUsadColors.current

    return when (this) {
        VehicleType.CAR -> usadColors.info to usadColors.infoContainer

        VehicleType.MOTORCYCLE -> Color(0xFF7544B8) to Color(0xFFF0E8FF)

        VehicleType.TRUCK -> usadColors.success to usadColors.successContainer

        VehicleType.OTHER -> Color(0xFFB66A16) to Color(0xFFFFF1DF)
    }
}