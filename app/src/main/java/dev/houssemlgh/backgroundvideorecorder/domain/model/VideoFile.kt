package dev.houssemlgh.backgroundvideorecorder.domain.model

data class VideoFile(

    val id: Long,

    val name: String,

    val path: String,

    val durationMillis: Long,

    val sizeBytes: Long,

    val createdAt: Long
)