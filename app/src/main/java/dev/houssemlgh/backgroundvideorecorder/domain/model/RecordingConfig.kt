package dev.houssemlgh.backgroundvideorecorder.domain.model

import dev.houssemlgh.backgroundvideorecorder.features.recorder.camera.CameraSelectorType

/**
 * Configuration parameters for a video recording.
 */
data class RecordingConfig(
    val videoQuality: String,
    val audioEnabled: Boolean,
    val cameraSelector: CameraSelectorType
)
