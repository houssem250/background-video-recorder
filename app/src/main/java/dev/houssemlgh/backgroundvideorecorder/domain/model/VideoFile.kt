package dev.houssemlgh.backgroundvideorecorder.domain.model

/**
 * Represents a recorded video file with its metadata.
 */
data class VideoFile(

    val id: Long,

    val name: String,

    val path: String,

    val durationMillis: Long,

    val sizeBytes: Long,

    val createdAt: Long
)