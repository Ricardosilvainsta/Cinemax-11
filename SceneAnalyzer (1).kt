package com.cinemax.proai.ml

import android.content.Context
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import com.cinemax.proai.domain.model.SceneAnalysis
import com.cinemax.proai.domain.model.SceneType
import com.cinemax.proai.domain.model.CameraSettings
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.label.ImageLabeling
import com.google.mlkit.vision.label.defaults.ImageLabelerOptions
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class SceneAnalyzer @Inject constructor(
    @ApplicationContext private val context: Context
) : ImageAnalysis.Analyzer {

    private val labeler = ImageLabeling.getClient(ImageLabelerOptions.DEFAULT_OPTIONS)
    
    var onSceneAnalyzed: ((SceneAnalysis) -> Unit)? = null

    @androidx.annotation.OptIn(androidx.camera.core.ExperimentalGetImage::class)
    override fun analyze(imageProxy: ImageProxy) {
        val mediaImage = imageProxy.image
        if (mediaImage != null) {
            val image = InputImage.fromMediaImage(mediaImage, imageProxy.imageInfo.rotationDegrees)
            
            labeler.process(image)
                .addOnSuccessListener { labels ->
                    val topLabel = labels.firstOrNull()
                    val sceneType = when (topLabel?.text?.lowercase()) {
                        "landscape" -> SceneType.LANDSCAPE
                        "person", "face" -> SceneType.PORTRAIT
                        "night" -> SceneType.NIGHT
                        "food" -> SceneType.FOOD
                        else -> SceneType.UNKNOWN
                    }
                    
                    val recommendedSettings = when (sceneType) {
                        SceneType.NIGHT -> CameraSettings(iso = 1600, shutterSpeed = 50000000L)
                        SceneType.LANDSCAPE -> CameraSettings(iso = 100, shutterSpeed = 1000000L)
                        else -> null
                    }

                    onSceneAnalyzed?.invoke(
                        SceneAnalysis(
                            sceneType = sceneType,
                            confidence = topLabel?.confidence ?: 0f,
                            recommendedSettings = recommendedSettings
                        )
                    )
                }
                .addOnCompleteListener {
                    imageProxy.close()
                }
        } else {
            imageProxy.close()
        }
    }
}
