package com.utp.hackaton.core.home.calendario

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.utp.hackaton.data.api.ServiceManager
import com.utp.hackaton.data.db.entity.EventEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CalendarioViewModel @Inject constructor(
    private val serviceManager: ServiceManager
) : ViewModel() {

    private val _events = MutableStateFlow<List<EventEntity>>(emptyList())
    val events: StateFlow<List<EventEntity>> get() = _events

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> get() = _isLoading

    init {
        getEvents()
    }

    fun getEvents() {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _events.value = serviceManager.fetchEvents()
            } finally {
                _isLoading.value = false
            }
        }
    }
}
