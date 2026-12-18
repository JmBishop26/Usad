package dev.jmbishop.usad.features.vehicle.domain.enums

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Interests
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.TwoWheeler
import androidx.compose.ui.graphics.vector.ImageVector

enum class VehicleType(
    val icon: ImageVector,
    val label: String
) {
    CAR(
        icon = Icons.Default.DirectionsCar,
        label = "Car"
    ),
    MOTORCYCLE(
        icon = Icons.Default.TwoWheeler,
        label = "Motorcycle"
    ),
    TRUCK(
        icon = Icons.Default.LocalShipping,
        label = "Truck"
    ),
    OTHER(
        icon = Icons.Default.Interests,
        label = "Other"
    );
    ;
}