package dev.houssemlgh.backgroundvideorecorder.domain.model

data class RecordingSession(

    val sessionId: String,

    val startTime: Long,

    val status: RecordingStatus,

    val outputPath: String
)