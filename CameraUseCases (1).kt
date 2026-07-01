package com.cinemax.proai.domain.usecase

import com.cinemax.proai.domain.model.CameraSettings
import com.cinemax.proai.domain.repository.CameraRepository
import javax.inject.Inject

class UpdateCameraSettingsUseCase @Inject constructor(
    private val repository: CameraRepository
) {
    suspend operator fun invoke(settings: CameraSettings) {
        repository.updateSettings(settings)
    }
}

class TakePhotoUseCase @Inject constructor(
    private val repository: CameraRepository
) {
    suspend operator fun invoke() {
        repository.takePhoto()
    }
}

class RecordVideoUseCase @Inject constructor(
    private val repository: CameraRepository
) {
    suspend fun start() = repository.startVideoRecording()
    suspend fun stop() = repository.stopVideoRecording()
}
