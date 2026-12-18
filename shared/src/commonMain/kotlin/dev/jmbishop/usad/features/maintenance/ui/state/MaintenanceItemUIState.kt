package dev.jmbishop.usad.features.maintenance.ui.state

import kotlin.uuid.Uuid

data class MaintenanceItemUIState(
    val id: String = Uuid.random().toString(),
    val name: String = "",
    val interval: String = "",

    // error
    val nameError: String? = null,
    val intervalError: String? = null
)
