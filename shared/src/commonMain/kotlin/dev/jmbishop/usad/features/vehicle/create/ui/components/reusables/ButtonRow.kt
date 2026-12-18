package dev.jmbishop.usad.features.vehicle.create.ui.components.reusables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.jmbishop.usad.core.ui.components.UsadButton
import dev.jmbishop.usad.core.ui.components.UsadButtonType

@Composable
fun ButtonRow(
    onBackButtonClick: (() -> Unit)? = null,
    onContinueButtonClick: () -> Unit,
    backButtonText: String = "Back",
    continueButtonText: String = "Next",
    isBackButtonEnabled: Boolean = true,
    isContinueButtonEnabled: Boolean = false,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        if (onBackButtonClick != null) {
            UsadButton(
                text = backButtonText,
                onClick = onBackButtonClick,
                modifier = Modifier.weight(1f),
                type = UsadButtonType.OUTLINED,
                enabled = isBackButtonEnabled
            )

            Spacer(modifier = Modifier.width(8.dp))
        }

        UsadButton(
            text = continueButtonText,
            modifier = Modifier.weight(1f),
            onClick = onContinueButtonClick,
            enabled = isContinueButtonEnabled
        )
    }
}