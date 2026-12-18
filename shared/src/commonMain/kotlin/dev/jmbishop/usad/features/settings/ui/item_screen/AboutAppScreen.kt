package dev.jmbishop.usad.features.settings.ui.item_screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Copyright
import androidx.compose.material.icons.filled.TrackChanges
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.jmbishop.usad.features.settings.ui.components.SettingsItem
import dev.jmbishop.usad.features.settings.ui.components.SettingsSection
import dev.jmbishop.usad.features.settings.ui.item_viewmodel.AboutAppViewModel
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.viewmodel.koinViewModel
import usad.shared.generated.resources.Res
import usad.shared.generated.resources.usad_launcher

@Composable
fun AboutAppScreen(
    modifier: Modifier
) {

    val viewModel: AboutAppViewModel = koinViewModel<AboutAppViewModel>()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = modifier.verticalScroll(rememberScrollState()).padding(16.dp),
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            BoxWithConstraints(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                val iconSize = (maxWidth * 0.40f).coerceIn(
                    minimumValue = 120.dp,
                    maximumValue = 160.dp
                )
                Image(
                    painter = painterResource(Res.drawable.usad_launcher),
                    contentDescription = "Usad App",
                    modifier = Modifier.size(iconSize),
                    contentScale = ContentScale.Fit
                )

            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Usad",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.SemiBold
                ),
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Drive. Track. Maintain.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        SettingsSection(title = "App Information") {
            SettingsItem(
                icon = Icons.Default.TrackChanges,
                title = "Version",
                trailingContent = {
                    Text(
                        text = uiState.appVersion,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            )
            HorizontalDivider()
            SettingsItem(
                icon = Icons.Default.Copyright,
                title = "Copyright",
                trailingContent = {
                    Text(
                        text = "© 2026 Usad. All rights reserved.",
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            )
        }

    }
}