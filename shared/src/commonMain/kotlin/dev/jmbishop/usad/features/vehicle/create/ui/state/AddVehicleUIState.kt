package dev.jmbishop.usad.features.vehicle.create.ui.state

import dev.jmbishop.usad.core.ui.state.FormSaveState
import dev.jmbishop.usad.features.maintenance.ui.state.MaintenanceItemUIState
import dev.jmbishop.usad.features.vehicle.create.ui.enums.AddVehicleStep
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit
import dev.jmbishop.usad.features.vehicle.domain.model.VehicleTypeModel

data class AddVehicleUIState(
    val currentStep: AddVehicleStep = AddVehicleStep.VEHICLE,
    val vehicleTypesState: VehicleTypesUIState = VehicleTypesUIState.Loading,
    val formSaveState: FormSaveState = FormSaveState.Idle,

    // VehicleModel
    val vehicleName: String = "",
    val vehicleType: VehicleTypeModel? = null,
    val vehicleBrand: String = "",
    val vehicleModel: String = "",

    // Odometer
    val odometerReading: String = "",
    val preferredDistanceUnit: DistanceUnit = DistanceUnit.KM,

    // Maintenance
    val addMaintenanceLater: Boolean = false,

    val maintenanceItemList: List<MaintenanceItemUIState> = listOf(MaintenanceItemUIState()),

    //vehicle error
    val vehicleTypeError: String? = null,
    val vehicleNameError: String? = null,
    val vehicleBrandError: String? = null,
    val vehicleModelError: String? = null,

    //odo error
    val odometerReadingError: String? = null,

    //maintenance error
    val maintenanceNameError: String? = null,
    val maintenanceIntervalError: String? = null,

    // General UI state
    val errorMessage: String? = null,
    val isSaving: Boolean = false
) {
    val isVehicleStepValid: Boolean
        get() = vehicleName.trim().isNotBlank() &&
                vehicleType != null &&
                vehicleTypeError == null &&
                vehicleNameError == null &&
                vehicleBrandError == null &&
                vehicleModelError == null

    val isOdometerStepValid: Boolean
        get() = odometerReading.trim().isNotBlank() && odometerReadingError == null

    val isMaintenanceStepValid: Boolean
        get() = addMaintenanceLater ||
                (
                        maintenanceItemList.isNotEmpty() && maintenanceItemList.all { item ->
                            item.name.trim().isNotBlank() &&
                                    item.interval.trim().toLongOrNull()?.let { it > 0 } == true &&
                                    item.nameError == null &&
                                    item.intervalError == null
                        }
                        )
}