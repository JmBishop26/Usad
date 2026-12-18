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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.jmbishop.usad.core.ui.UsadTheme
import dev.jmbishop.usad.core.ui.enums.BackgroundType
import dev.jmbishop.usad.core.ui.enums.getBackgroundColor

@Composable
fun UsadSuccessScreen(
    isVisible: Boolean = true,
    modifier: Modifier = Modifier
        .fillMaxSize()
        .padding(16.dp),
    title: String = "Saved successfully!",
    message: String = "Your changes have been saved.",
    background: BackgroundType = BackgroundType.SOLID,
    primaryActionText: String = "Continue",
    onPrimaryAction: () -> Unit,
    secondaryAction: (@Composable () -> Unit)? = null
) {
    if (!isVisible) return

    val isSolid = background == BackgroundType.SOLID

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(background.getBackgroundColor()),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = modifier,
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Success content
            Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = null,
                modifier = Modifier.size(80.dp),
                tint = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = title,
                style = MaterialTheme.typography.headlineSmall,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )

            if (!isSolid) {
                Spacer(modifier = Modifier.height(24.dp))

                UsadButton(
                    onClick = onPrimaryAction,
                    modifier = Modifier,
                    text = primaryActionText
                )

                secondaryAction?.let {
                    Spacer(modifier = Modifier.height(12.dp))
                    it()
                }
            }
        }

        if (isSolid) {
            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                UsadButton(
                    onClick = onPrimaryAction,
                    modifier = Modifier.fillMaxWidth(),
                    text = primaryActionText
                )

                secondaryAction?.let {
                    Spacer(modifier = Modifier.height(12.dp))
                    it()
                }
            }
        }
    }
}

@Composable
@Preview
fun SuccessPreview() {
    UsadTheme {
        UsadSuccessScreen(
            background = BackgroundType.SOLID,
            onPrimaryAction = {}
        )
    }
}