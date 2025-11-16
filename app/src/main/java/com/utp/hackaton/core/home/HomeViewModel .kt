package com.utp.hackaton.core.home

import android.content.res.AssetFileDescriptor
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


data class HomeUiState(
    val videoDescriptor: AssetFileDescriptor? = null,
    val videoUri: String = "",
    val isLoading: Boolean = true,
    val error: String? = null,
    val showVideoDialog: Boolean = false,
    val showCedulaDialog: Boolean = false,
    val currentVideoPath: String = "vota.mp4"
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val videoRepository: VideoRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadVideo()
    }

    private fun loadVideo() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            try {
                val descriptor = videoRepository.getVideoDescriptor()
                val uri = videoRepository.getVideoUri()

                _uiState.value = _uiState.value.copy(
                    videoDescriptor = descriptor,
                    videoUri = uri,
                    isLoading = false,
                    error = if (descriptor == null) "Video no encontrado" else null
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message
                )
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        _uiState.value.videoDescriptor?.close()
    }

    fun showVideoDialog() {
        _uiState.value = _uiState.value.copy(
            showVideoDialog = true,
            currentVideoPath = "vota.mp4"
        )
    }

    fun hideVideoDialog() {
        _uiState.value = _uiState.value.copy(showVideoDialog = false)
    }

    fun showCedulaVideoDialog() {
        _uiState.value = _uiState.value.copy(
            showCedulaDialog = true,
            currentVideoPath = "cedula.mp4"
        )
    }

    fun hideCedulaVideoDialog() {
        _uiState.value = _uiState.value.copy(showCedulaDialog = false)
    }
}