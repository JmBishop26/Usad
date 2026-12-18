package dev.jmbishop.usad.core.ui.state

sealed interface FormSaveState {
    data object Idle : FormSaveState
    data object Loading : FormSaveState
    data object Success : FormSaveState

    data class Error(
        val message: String
    ) : FormSaveState
}