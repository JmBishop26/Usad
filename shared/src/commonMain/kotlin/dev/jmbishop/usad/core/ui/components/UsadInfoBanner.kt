package dev.jmbishop.usad.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import dev.jmbishop.usad.core.ui.LocalUsadColors
import dev.jmbishop.usad.core.ui.enums.InfoBannerType


@Composable
fun UsadInfoBanner(
    message: String,
    modifier: Modifier = Modifier,
    type: InfoBannerType = InfoBannerType.INFORMATION,
    title: String? = null
) {
    val colors = LocalUsadColors.current

    val (containerColor, contentColor, icon) = when (type) {
        InfoBannerType.INFORMATION -> Triple(
            colors.infoContainer,
            colors.info,
            Icons.Default.Info
        )

        InfoBannerType.WARNING -> Triple(
            colors.warningContainer,
            colors.warning,
            Icons.Default.Warning
        )

        InfoBannerType.CRITICAL -> Triple(
            MaterialTheme.colorScheme.errorContainer,
            colors.error,
            Icons.Default.Error
        )

        InfoBannerType.SUCCESS -> Triple(
            colors.successContainer,
            colors.success,
            Icons.Default.CheckCircle
        )
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(
                color = containerColor,
                shape = MaterialTheme.shapes.medium
            )
            .border(
                width = 1.dp,
                color = contentColor,
                shape = MaterialTheme.shapes.medium
            )
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.Top
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = contentColor,
            modifier = Modifier.size(22.dp)
        )

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            title?.let {
                Text(
                    text = it,
                    style = MaterialTheme.typography.titleSmall,
                    color = contentColor
                )
            }

            Text(
                text = message,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Medium,
                color = contentColor
            )
        }
    }
}