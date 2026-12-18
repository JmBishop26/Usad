package dev.jmbishop.usad.features.dashboard.domain.model

import dev.jmbishop.usad.core.domain.model.DropdownModel
import dev.jmbishop.usad.features.vehicle.domain.enums.VehicleType

data class LoadDashboardResultModel(
    val vehicleDropdownModelList: List<DropdownModel>,
    val selectedVehicleName: String,
    val selectedVehicleId: Long,
    val dashboardDataModel: DashboardDataModel,
    val selectedVehicleType: VehicleType
)