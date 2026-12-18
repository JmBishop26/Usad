package dev.jmbishop.usad.core.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.LocalRippleConfiguration
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RippleConfiguration
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import dev.jmbishop.usad.core.ui.LocalUsadColors


@Composable
fun UsadButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    type: UsadButtonType = UsadButtonType.FILLED,
    color: UsadButtonColor = UsadButtonColor.PRIMARY,
    enabled: Boolean = true,
    shape: Shape = RoundedCornerShape(28.dp),
    contentPadding: PaddingValues = PaddingValues(
        horizontal = 20.dp,
        vertical = 8.dp
    ),
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    textStyle: TextStyle = MaterialTheme.typography.bodyLarge,
    showRipple: Boolean = true,
    content: @Composable RowScope.() -> Unit = {}
) {
    val colorScheme = MaterialTheme.colorScheme
    val usadColors = LocalUsadColors.current

    val (containerColor, contentColor) = when (color) {
        UsadButtonColor.PRIMARY -> Pair(
            colorScheme.primary,
            colorScheme.onPrimary
        )

        UsadButtonColor.SUCCESS -> Pair(
            usadColors.success,
            colorScheme.onPrimary
        )

        UsadButtonColor.WARNING -> Pair(
            usadColors.warning,
            colorScheme.onPrimary
        )

        UsadButtonColor.ERROR -> Pair(
            colorScheme.error,
            colorScheme.onError
        )
    }

    @Composable
    fun Content(type: UsadButtonType) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            if (leadingIcon != null) {
                leadingIcon()
                Spacer(modifier = Modifier.width(8.dp))
            }

            if (text.isNotEmpty()) {
                Text(
                    text = text,
                    style = textStyle.copy(
                        fontWeight = FontWeight.Bold,
                        color = if (type == UsadButtonType.FILLED) contentColor else containerColor
                    )
                )
            }

            if (trailingIcon != null) {
                Spacer(modifier = Modifier.width(8.dp))
                trailingIcon()
            }

            content()
        }
    }

    CompositionLocalProvider(
        LocalRippleConfiguration provides if (showRipple) {
            RippleConfiguration()
        } else {
            null
        }
    ) {
        when (type) {
            UsadButtonType.FILLED -> {
                Button(
                    onClick = onClick,
                    modifier = modifier,
                    enabled = enabled,
                    shape = shape,
                    contentPadding = contentPadding,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = containerColor,
                        contentColor = contentColor
                    )
                ) {
                    Content(type = type)
                }
            }

            UsadButtonType.OUTLINED -> {
                OutlinedButton(
                    onClick = onClick,
                    modifier = modifier,
                    enabled = enabled,
                    shape = shape,
                    contentPadding = contentPadding,
                    border = BorderStroke(
                        1.dp,
                        containerColor
                    ),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = containerColor
                    )
                ) {
                    Content(type = type)
                }
            }

            UsadButtonType.TEXT -> {
                TextButton(
                    onClick = onClick,
                    modifier = modifier,
                    enabled = enabled,
                    shape = shape,
                    contentPadding = contentPadding,
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = containerColor
                    )
                ) {
                    Content(type = type)
                }
            }
        }
    }
}

enum class UsadButtonType {
    FILLED,
    OUTLINED,
    TEXT
}

enum class UsadButtonColor {
    PRIMARY,
    SUCCESS,
    WARNING,
    ERROR
}