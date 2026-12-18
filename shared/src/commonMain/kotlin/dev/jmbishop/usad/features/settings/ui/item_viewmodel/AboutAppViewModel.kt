package dev.jmbishop.usad.features.settings.ui.item_viewmodel

import androidx.lifecycle.ViewModel
import dev.jmbishop.usad.core.appinfo.AppInfoProvider
import dev.jmbishop.usad.features.settings.ui.state.AboutAppUIState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class AboutAppViewModel(
    private val appInfoProvider: AppInfoProvider
) : ViewModel() {

    private val _uiState = MutableStateFlow(AboutAppUIState())
    val uiState = _uiState.asStateFlow()

    init {
        loadAppInfo()
    }

    private fun loadAppInfo() {
        _uiState.update {
            it.copy(
                appVersion = appInfoProvider.getAppVersion()
            )
        }
    }
}