package dev.houssemlgh.backgroundvideorecorder.domain.model

/**
 * Configuration parameters for a video recording.
 */
data class RecordingConfig(

    val videoQuality: String,

    val audioEnabled: Boolean,

    val useFrontCamera: Boolean
)