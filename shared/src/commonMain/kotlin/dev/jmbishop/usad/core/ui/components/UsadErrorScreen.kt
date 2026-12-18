package dev.jmbishop.usad.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import dev.jmbishop.usad.core.ui.enums.BackgroundType
import dev.jmbishop.usad.core.ui.enums.getBackgroundColor

@Composable
fun UsadErrorScreen(
    isVisible: Boolean = true,
    modifier: Modifier = Modifier
        .fillMaxSize()
        .padding(16.dp),
    message: String = "Something went wrong. Please try again.",
    backgroundType: BackgroundType = BackgroundType.SOLID,
    onRetry: () -> Unit,
    secondaryAction: (@Composable () -> Unit)? = null
) {
    if (!isVisible) return

    val isSolid = backgroundType == BackgroundType.SOLID
    val colorScheme = MaterialTheme.colorScheme

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundType.getBackgroundColor()),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = if (!isSolid) {
                modifier
                    .background(
                        color = colorScheme.surface,
                        shape = RoundedCornerShape(24.dp)
                    )
                    .padding(24.dp)
            } else {
                modifier
            },
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            UsadGifImage(
                resource = "files/error-vehicle.gif",
                contentDescription = null,
                modifier = Modifier.size(200.dp)
            )

            Spacer(Modifier.height(24.dp))

            Text(
                text = "Oops!",
                style = MaterialTheme.typography.titleLarge,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
                color = colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )

            if (!isSolid) {
                Spacer(Modifier.height(24.dp))

                Column(
                    modifier = Modifier.padding(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    UsadButton(
                        onClick = onRetry,
                        text = "Retry",
                        textStyle = MaterialTheme.typography.labelMedium,
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Refresh,
                                contentDescription = "Retry"
                            )
                        },
                        modifier = Modifier.fillMaxWidth()
                    )

                    secondaryAction?.let {
                        it()
                    }
                }
            }
        }

        if (isSolid) {
            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                UsadButton(
                    onClick = onRetry,
                    modifier = Modifier.fillMaxWidth(),
                    text = "Try Again",
                    textStyle = MaterialTheme.typography.labelMedium,
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = "Retry"
                        )
                    }
                )
                secondaryAction?.let {
                    it()
                }
            }
        }
    }
}