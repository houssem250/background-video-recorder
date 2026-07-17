package dev.houssemlgh.backgroundvideorecorder.features.recorder.state

/**
 * Represents the state of permissions required for recording.
 */
data class PermissionUiState(
    val cameraGranted: Boolean = false,
    val audioGranted: Boolean = false,
    val notificationGranted: Boolean = false
)
