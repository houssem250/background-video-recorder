package dev.houssemlgh.backgroundvideorecorder.domain.model

data class RecordingConfig(

    val videoQuality: String,

    val audioEnabled: Boolean,

    val useFrontCamera: Boolean
)