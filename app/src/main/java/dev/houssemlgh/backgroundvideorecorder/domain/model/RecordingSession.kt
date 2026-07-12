package dev.houssemlgh.backgroundvideorecorder.domain.model

/**
 * Information about an active or completed recording session.
 */
data class RecordingSession(

    val sessionId: String,

    val startTime: Long,

    val status: RecordingStatus,

    val outputPath: String
)