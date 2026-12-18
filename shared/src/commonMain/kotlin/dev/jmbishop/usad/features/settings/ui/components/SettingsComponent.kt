package dev.jmbishop.usad.features.settings.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Backup
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import dev.jmbishop.usad.core.ui.ThemeMode
import dev.jmbishop.usad.features.settings.ui.state.SettingsUIState
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit

@Composable
fun SettingsComponents(
    modifier: Modifier,
    state: SettingsUIState.Success,
    onPreferredDistanceUnitChange: (DistanceUnit) -> Unit,
    onMaintenanceNotificationChange: (Boolean) -> Unit,
    onThemeModeChange: (ThemeMode) -> Unit,
    onAboutAppClick: () -> Unit
) {

    var showDistanceUnitDialog by remember {
        mutableStateOf(false)
    }
    var showThemeModeDialog by remember {
        mutableStateOf(false)
    }

    val preferredDistanceUnit = state.preferredDistanceUnit

    Column(
        modifier = modifier.verticalScroll(rememberScrollState()).padding(16.dp)
    ) {
        Text(
            text = "Personalize Usad",
            style = MaterialTheme.typography.titleLarge.copy(
                fontWeight = FontWeight.Bold
            )
        )

        Text(
            text = "Manage your preferences and app experience.",
            style = MaterialTheme.typography.labelMedium
        )


        Spacer(modifier = Modifier.height(32.dp))

        SettingsSection(title = "Preferences") {
            SettingsItem(
                icon = Icons.Default.Speed,
                title = "Distance Unit",
                description = "Choose your preferred distance unit",
                onClick = { showDistanceUnitDialog = true },
                trailingContent = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = preferredDistanceUnit.name,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Icon(
                            imageVector = Icons.Default.ChevronRight,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            )

            HorizontalDivider()

            SettingsItem(
                icon = Icons.Default.DarkMode,
                title = "Theme",
                description = "Choose how the app appearance is applied",
                onClick = {
                    showThemeModeDialog = true
                },
                trailingContent = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = state.themeMode.name.lowercase()
                                .replaceFirstChar { it.uppercase() },
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Icon(
                            imageVector = Icons.Default.ChevronRight,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            )
        }


        Spacer(modifier = Modifier.height(16.dp))

        SettingsSection(title = "Notifications") {
            SettingsItem(
                icon = Icons.Filled.Notifications,
                title = "Maintenance Reminders",
                description = if (state.notificationPermissionAllowed) {
                    "Get notified when maintenance is due"
                } else {
                    "Notifications are blocked in system settings."
                },
                trailingContent = {
                    BoxWithConstraints {
                        val scale = (maxWidth / 52.dp).coerceIn(0.6f, 0.85f)

                        Switch(
                            checked = state.globalMaintenanceNotificationEnabled,
                            onCheckedChange = onMaintenanceNotificationChange,
                            modifier = Modifier.scale(scale)
                        )
                    }
                }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        SettingsSection(title = "Data & Storage") {
            SettingsItem(
                icon = Icons.Filled.Backup,
                title = "Backup & Restore",
                description = "Manage your app data",
                comingSoon = true,
            )

            HorizontalDivider()

            SettingsItem(
                icon = Icons.Filled.Delete,
                title = "Clear App Data",
                description = "Delete locally stored app data",
                comingSoon = true,
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        SettingsSection(title = "About") {
            SettingsItem(
                icon = Icons.Filled.Info,
                title = "About this app",
                description = "App information and version",
                onClick = onAboutAppClick,
            )

        }


        if (showDistanceUnitDialog) {
            DistanceUnitDialog(
                selectedUnit = preferredDistanceUnit,
                onDismiss = {
                    showDistanceUnitDialog = false
                },
                onUnitSelected = { unit ->
                    onPreferredDistanceUnitChange(unit)
                    showDistanceUnitDialog = false
                }
            )
        }

        if (showThemeModeDialog) {
            ThemeModeDialog(
                selectedThemeMode = state.themeMode,
                onDismiss = {
                    showThemeModeDialog = false
                },
                onThemeModeSelected = { themeMode ->
                    onThemeModeChange(themeMode)
                    showThemeModeDialog = false
                }
            )
        }


    }

}