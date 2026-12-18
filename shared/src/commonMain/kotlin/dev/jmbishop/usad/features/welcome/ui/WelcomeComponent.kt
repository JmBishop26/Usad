package dev.jmbishop.usad.features.welcome.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import dev.jmbishop.usad.core.ui.components.UsadButton
import org.jetbrains.compose.resources.painterResource
import usad.shared.generated.resources.Res
import usad.shared.generated.resources.welcome_road

@Composable
fun WelcomeComponent(
    onGetStartedClick: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().navigationBarsPadding().padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Image(
            painter = painterResource(Res.drawable.welcome_road),
            contentDescription = "Welcome to Usad",
            modifier = Modifier.fillMaxWidth()
                .clip(MaterialTheme.shapes.large)
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                "Track Your Mileage",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                "Stay on Top of Maintenance",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Let the app automatically track your trips and remind you when it's time for your next service.",
                textAlign = TextAlign.Center,
            )
        }

        UsadButton(
            onClick = onGetStartedClick,
            modifier = Modifier.fillMaxWidth(),
            text = "Get Started"
        )

    }
}