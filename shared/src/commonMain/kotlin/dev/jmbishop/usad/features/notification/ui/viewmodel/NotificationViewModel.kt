package dev.jmbishop.usad.features.notification.ui.viewmodel

import androidx.lifecycle.ViewModel
import dev.jmbishop.usad.features.notification.domain.model.AppNotificationModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class NotificationViewModel : ViewModel() {

    private val _notifications =
        MutableStateFlow<List<AppNotificationModel>>(emptyList())

    val notifications = _notifications.asStateFlow()

    fun showNotifications(notifications: List<AppNotificationModel>) {
        _notifications.value = notifications
    }

    fun dismissNotification(id: Int) {
        _notifications.update { list ->
            list.filterNot { it.id == id }
        }
    }

    fun clearNotifications() {
        _notifications.value = emptyList()
    }
}