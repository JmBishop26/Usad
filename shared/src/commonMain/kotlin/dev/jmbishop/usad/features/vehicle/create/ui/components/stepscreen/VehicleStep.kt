package dev.jmbishop.usad.features.vehicle.create.ui.components.stepscreen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import dev.jmbishop.usad.core.ui.components.UsadOutlinedTextField
import dev.jmbishop.usad.features.vehicle.create.ui.components.reusables.ButtonRow
import dev.jmbishop.usad.features.vehicle.create.ui.state.AddVehicleUIState
import dev.jmbishop.usad.features.vehicle.domain.enums.VehicleType
import dev.jmbishop.usad.features.vehicle.domain.model.VehicleTypeModel

@Composable
fun VehicleStep(
    state: AddVehicleUIState,
    onVehicleTypeChange: (VehicleTypeModel) -> Unit,
    onVehicleNameChange: (String) -> Unit,
    onBrandChange: (String) -> Unit,
    onModelChange: (String) -> Unit,
    onNextButtonClick: () -> Unit,
    vehicleTypeList: List<VehicleTypeModel>
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .imePadding()
    ) {

        Column(
            modifier = Modifier.weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(vertical = 16.dp)
        ) {
            Text(
                text = "New Vehicle",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold
                )
            )

            Spacer(modifier = Modifier.height(8.dp))

            VehicleTypeSelector(
                selectedType = state.vehicleType?.type,
                onTypeSelected = { onVehicleTypeChange(it) },
                vehicleTypeList = vehicleTypeList
            )

            Spacer(modifier = Modifier.height(12.dp))

            UsadOutlinedTextField(
                value = state.vehicleName,
                onValueChange = { onVehicleNameChange(it) },
                label = "Vehicle Name",
                placeholder = "e.g Honda Click 125, My Motor, Blackie...",
                maxLength = 50,
                isError = state.vehicleNameError != null,
                supportingText = state.vehicleNameError,
                required = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            UsadOutlinedTextField(
                value = state.vehicleBrand,
                onValueChange = { onBrandChange(it) },
                label = "Vehicle Brand",
                placeholder = "e.g Honda, Yamaha, Toyota, BMW, Hyundai, Rusi...",
                maxLength = 50,
                isError = state.vehicleBrandError != null,
                supportingText = state.vehicleBrandError
            )

            Spacer(modifier = Modifier.height(12.dp))

            UsadOutlinedTextField(
                value = state.vehicleModel,
                onValueChange = { onModelChange(it) },
                label = "Vehicle Model",
                placeholder = "e.g Click 125, Vios, CR-V, Airblade 160, NMAX, City...",
                maxLength = 50,
                isError = state.vehicleModelError != null,
                supportingText = state.vehicleModelError
            )
        }

        Spacer(modifier = Modifier.height(12.dp))


        ButtonRow(
            onContinueButtonClick = onNextButtonClick,
            isContinueButtonEnabled = state.isVehicleStepValid
        )

    }

}


@Composable
fun VehicleTypeSelector(
    selectedType: VehicleType?,
    onTypeSelected: (VehicleTypeModel) -> Unit,
    modifier: Modifier = Modifier,
    vehicleTypeList: List<VehicleTypeModel>,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        vehicleTypeList.filter {
            it.isActive
        }.forEach { vehicleType ->
            val isSelected = selectedType == vehicleType.type

            Card(
                modifier = Modifier
                    .weight(1f)
                    .clickable {
                        onTypeSelected(vehicleType)
                    },
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(
                    width = if (isSelected) 2.dp else 1.dp,
                    color = if (isSelected) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.outlineVariant
                    }
                ),
                colors = CardDefaults.cardColors(
                    containerColor = if (isSelected) {
                        MaterialTheme.colorScheme.primaryContainer
                    } else {
                        MaterialTheme.colorScheme.surface
                    }
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            horizontal = 4.dp,
                            vertical = 12.dp
                        ),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = vehicleType.type.icon,
                        contentDescription = null,
                        modifier = Modifier.size(28.dp),
                        tint = if (isSelected) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        }
                    )

                    Text(
                        text = vehicleType.type.label,
                        style = MaterialTheme.typography.labelSmall,
                        color = if (isSelected) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.onSurface
                        },
                        maxLines = 1,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}