package dev.jmbishop.usad.core.ui

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class UsadColors(
    // Success
    val success: Color,
    val successContainer: Color,

    // Warning
    val warning: Color,
    val warningContainer: Color,

    // Error
    val error: Color,
    val errorContainer: Color,

    // Information
    val info: Color,
    val infoContainer: Color,

    // Tracking / GPS
    val tracking: Color,
    val trackingContainer: Color,

    // Maintenance
    val maintenance: Color,
    val maintenanceContainer: Color,

    // Orange
    val orange: Color,
    val orangeContainer: Color,
)

val LightUsadColors = UsadColors(
    success = LightSuccess,
    successContainer = LightSuccessContainer,

    warning = LightWarning,
    warningContainer = LightWarningContainer,

    error = LightError,
    errorContainer = LightErrorContainer,

    info = LightInfo,
    infoContainer = LightInfoContainer,

    tracking = LightSuccess,
    trackingContainer = LightSuccessContainer,

    maintenance = LightPrimary,
    maintenanceContainer = LightPrimaryContainer,

    orange = LightOrange,
    orangeContainer = LightOrangeContainer
)

val DarkUsadColors = UsadColors(
    success = DarkSuccess,
    successContainer = DarkSuccessContainer,

    warning = DarkWarning,
    warningContainer = DarkWarningContainer,

    error = DarkError,
    errorContainer = DarkErrorContainer,

    info = DarkInfo,
    infoContainer = DarkInfoContainer,

    tracking = DarkSuccess,
    trackingContainer = DarkSuccessContainer,

    maintenance = DarkPrimary,
    maintenanceContainer = DarkPrimaryContainer,

    orange = DarkOrange,
    orangeContainer = DarkOrangeContainer
)

val LocalUsadColors = staticCompositionLocalOf {
    LightUsadColors
}