package dev.jmbishop.usad.features.vehicle.create.ui.components.stepscreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import dev.jmbishop.usad.core.domain.model.DropdownModel
import dev.jmbishop.usad.core.ui.components.UsadOutlinedTextField
import dev.jmbishop.usad.features.vehicle.create.ui.components.reusables.ButtonRow
import dev.jmbishop.usad.features.vehicle.create.ui.state.AddVehicleUIState
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit
import org.jetbrains.compose.resources.painterResource
import usad.shared.generated.resources.Res
import usad.shared.generated.resources.odometer

@Composable
fun OdometerStep(
    onBackButtonClick: () -> Unit,
    onNextButtonClick: () -> Unit,
    state: AddVehicleUIState,
    onOdometerValueChange: (String) -> Unit,
    onOdometerUnitChange: (String) -> Unit,
    dropdownModelList: List<DropdownModel>,
) {

    var expanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .imePadding(),
    ) {

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(vertical = 16.dp)
        ) {
            Text(
                text = "Current Odometer",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold
                )
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Enter your vehicle's current odometer reading. " +
                        "This will be used as the starting point for tracking mileage.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(24.dp))

            Box {
                UsadOutlinedTextField(
                    modifier = Modifier.fillMaxWidth(),
                    value = state.preferredDistanceUnit.name,
                    onValueChange = onOdometerUnitChange,
                    readOnly = true,
                    label = "Preferred Distance Unit",
                    trailingIcon = {
                        IconButton(onClick = { expanded = true }) {
                            Icon(
                                imageVector = Icons.Default.ArrowDropDown,
                                contentDescription = "Select distance unit"
                            )
                        }
                    },
                )
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .padding(end = 56.dp)
                        .clickable { expanded = true }
                )

                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    dropdownModelList.forEach { unit ->
                        DropdownMenuItem(
                            text = {
                                Text(
                                    text = "${DistanceUnit.valueOf(unit.name).longName} (${unit.name})",
                                    fontWeight = FontWeight.Bold
                                )
                            },
                            onClick = {
                                onOdometerUnitChange(unit.value)
                                expanded = false
                            }
                        )
                    }
                }
            }

            UsadOutlinedTextField(
                value = state.odometerReading,
                onValueChange = onOdometerValueChange,
                required = true,
                placeholder = "e.g. 12345, 11111, 500, 600",
                label = "Odometer Reading",
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                ),
                trailingIcon = {
                    Text(
                        text = state.preferredDistanceUnit.name,
                        fontWeight = FontWeight.Bold,
                    )
                },
            )


            Spacer(modifier = Modifier.height(32.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(Res.drawable.odometer),
                    contentDescription = "Odometer Icon",
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 200.dp),
                    contentScale = ContentScale.Fit
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        ButtonRow(
            onBackButtonClick = onBackButtonClick,
            onContinueButtonClick = onNextButtonClick,
            isContinueButtonEnabled = state.isOdometerStepValid
        )

    }
}

@Composable
fun TextFieldWithDropDown(
    textFieldValue: String,
    onTextFieldValueChange: (String) -> Unit,
    dropdownValue: String,
    onDropdownValueChange: (String) -> Unit,
    dropdownList: List<DropdownModel>,
    placeholder: String? = null,
    textFieldLabel: String? = null,
    dropDownLabel: String = "Unit",
    requiredTextField: Boolean = true
) {
    var expanded by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        UsadOutlinedTextField(
            value = textFieldValue,
            onValueChange = { onTextFieldValueChange(it) },
            modifier = Modifier.weight(1f),
            placeholder = placeholder,
            label = textFieldLabel,
            singleLine = true,
            shape = RoundedCornerShape(
                topStart = 12.dp, bottomStart = 12.dp,
                topEnd = 0.dp, bottomEnd = 0.dp
            ),
            required = requiredTextField
        )

        Box(
            modifier = Modifier
                .width(100.dp)
                .offset(x = (-1).dp)
        ) {
            UsadOutlinedTextField(
                value = dropdownValue,
                onValueChange = { onDropdownValueChange(it) },
                readOnly = true,
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                trailingIcon = {
                    Icon(Icons.Default.ArrowDropDown, contentDescription = null)
                },
                shape = RoundedCornerShape(
                    topStart = 0.dp, bottomStart = 0.dp,
                    topEnd = 12.dp, bottomEnd = 12.dp
                ),
                label = dropDownLabel
            )

            // Tap target that always works
            Box(
                modifier = Modifier.matchParentSize().clickable { expanded = true }
            )

            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                dropdownList.forEach { dropdown ->
                    DropdownMenuItem(
                        text = { Text(dropdown.name) },
                        onClick = {
                            onDropdownValueChange(dropdown.value)
                            expanded = false
                        }
                    )
                }
            }
        }
    }
}