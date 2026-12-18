package dev.jmbishop.usad.core.common.coroutines

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

fun ViewModel.launchWithErrorHandling(
    onError: (Exception) -> Unit,
    onFinally: (() -> Unit)? = null,
    block: suspend CoroutineScope.() -> Unit,
) {
    viewModelScope.launch {
        try {
            block()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            onError(e)
        } finally {
            onFinally?.invoke()
        }
    }
}