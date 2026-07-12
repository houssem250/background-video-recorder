package dev.houssemlgh.backgroundvideorecorder.domain.model

/**
 * Represents the persistent configuration settings for the user.
 *
 * This class encapsulates user preferences such as camera behavior and video quality,
 * which are typically persisted in local storage (e.g., DataStore or SharedPreferences).
 *
 * @property showPreview Whether a camera preview should be visible during recording.
 * @property autoRotate Whether the video orientation should follow the device rotation.
 * @property defaultQuality The default resolution/bitrate for new recordings (e.g., "HD", "SD").
 */
data class UserSettings(
    val showPreview: Boolean,
    val autoRotate: Boolean,
    val defaultQuality: String
)
