package dev.houssemlgh.backgroundvideorecorder.domain.model

/**
 * Represents the persistent settings configured by the user.
 */
data class UserSettings(

    val showPreview: Boolean,

    val autoRotate: Boolean,

    val defaultQuality: String
)