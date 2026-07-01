package com.cinemax.proai.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cinemax.proai.domain.model.CameraMode
import com.cinemax.proai.domain.model.CameraSettings
import com.cinemax.proai.domain.usecase.TakePhotoUseCase
import com.cinemax.proai.domain.usecase.UpdateCameraSettingsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CameraViewModel @Inject constructor(
    private val takePhotoUseCase: TakePhotoUseCase,
    private val updateCameraSettingsUseCase: UpdateCameraSettingsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(CameraUiState())
    val uiState: StateFlow<CameraUiState> = _uiState

    fun onEvent(event: CameraEvent) {
        when (event) {
            is CameraEvent.OnShutterClick -> {
                viewModelScope.launch { takePhotoUseCase() }
            }
            is CameraEvent.OnModeChange -> {
                _uiState.value = _uiState.value.copy(mode = event.mode)
            }
            is CameraEvent.OnIsoChange -> {
                val newSettings = _uiState.value.settings.copy(iso = event.iso)
                _uiState.value = _uiState.value.copy(settings = newSettings)
                viewModelScope.launch { updateCameraSettingsUseCase(newSettings) }
            }
        }
    }
}

data class CameraUiState(
    val mode: CameraMode = CameraMode.PHOTO,
    val settings: CameraSettings = CameraSettings(),
    val isRecording: Boolean = false,
    val currentScene: String = "Auto"
)

sealed class CameraEvent {
    object OnShutterClick : CameraEvent()
    data class OnModeChange(val mode: CameraMode) : CameraEvent()
    data class OnIsoChange(val iso: Int) : CameraEvent()
}
