package com.cinemax.proai.domain.repository

import com.cinemax.proai.domain.model.CameraSettings
import com.cinemax.proai.domain.model.CameraMode
import kotlinx.coroutines.flow.Flow

interface CameraRepository {
    fun getCameraSettings(): Flow<CameraSettings>
    suspend fun updateSettings(settings: CameraSettings)
    suspend fun setCameraMode(mode: CameraMode)
    suspend fun takePhoto()
    suspend fun startVideoRecording()
    suspend fun stopVideoRecording()
    fun isHardwareSupported(): Boolean
}
