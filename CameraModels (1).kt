package com.cinemax.proai.domain.model

data class CameraSettings(
    val iso: Int = 100,
    val shutterSpeed: Long = 1000000L, // em nanossegundos
    val exposureCompensation: Int = 0,
    val whiteBalance: WhiteBalanceMode = WhiteBalanceMode.AUTO,
    val focusDistance: Float = 0f,
    val isAutoExposureLocked: Boolean = false,
    val isAutoFocusLocked: Boolean = false
)

enum class WhiteBalanceMode {
    AUTO, INCANDESCENT, FLUORESCENT, DAYLIGHT, CLOUDY, SHADE, MANUAL
}

enum class CameraMode {
    PHOTO, VIDEO, CINEMA, PORTRAIT, NIGHT, ASTRO, LONG_EXPOSURE, TIME_LAPSE, SLOW_MOTION, HYPERLAPSE, PRO, AI
}

data class SceneAnalysis(
    val sceneType: SceneType = SceneType.UNKNOWN,
    val confidence: Float = 0f,
    val recommendedSettings: CameraSettings? = null
)

enum class SceneType {
    UNKNOWN, LANDSCAPE, PORTRAIT, NIGHT, MACRO, DOCUMENT, FOOD, SKY, SUNSET, LOW_LIGHT, BRIGHT_LIGHT
}
