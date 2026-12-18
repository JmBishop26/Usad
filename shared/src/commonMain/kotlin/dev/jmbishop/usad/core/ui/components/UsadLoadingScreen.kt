package dev.jmbishop.usad.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import dev.jmbishop.usad.core.ui.enums.BackgroundType
import dev.jmbishop.usad.core.ui.enums.getBackgroundColor

@Composable
fun UsadLoadingScreen(
    modifier: Modifier = Modifier.fillMaxSize(),
    heading: String = "Almost there!",
    message: String = "Getting things ready...",
    background: BackgroundType = BackgroundType.SOLID,
    isVisible: Boolean = true,
) {
    if (!isVisible) return

    val isSolid = background == BackgroundType.SOLID
    val colorScheme = MaterialTheme.colorScheme

    Box(
        modifier = modifier
            .background(background.getBackgroundColor())
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = {}
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .then(
                    if (!isSolid) {
                        Modifier
                            .background(
                                color = colorScheme.surface,
                                shape = RoundedCornerShape(16.dp)
                            )
                            .padding(24.dp)
                    } else {
                        Modifier.padding(16.dp)
                    }
                ),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            UsadGifImage(
                resource = "files/loading-vehicle.gif",
                contentDescription = null,
                modifier = Modifier.size(200.dp)
            )

            Spacer(Modifier.height(16.dp))

            Text(
                text = heading,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold,
                color = colorScheme.onSurface,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = message,
                style = MaterialTheme.typography.bodyLarge,
                color = colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(20.dp))

            CircularProgressIndicator(
                modifier = Modifier.size(32.dp),
                strokeWidth = 2.dp
            )
        }
    }
}