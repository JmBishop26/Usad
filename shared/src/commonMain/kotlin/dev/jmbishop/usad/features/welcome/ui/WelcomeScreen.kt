package dev.jmbishop.usad.features.welcome.ui

import androidx.compose.runtime.Composable

@Composable
fun WelcomeScreen(
    onGetStartedClick: () -> Unit
) {
    WelcomeComponent(onGetStartedClick)
}