package dev.houssemlgh.backgroundvideorecorder.domain.model

import android.net.Uri

/**
 * Represents a video file recorded by the application.
 */
data class VideoItem(
    val id: Long,
    val name: String,
    val uri: Uri,
    val duration: Long,
    val dateAdded: Long,
    val size: Long
)
