package dev.houssemlgh.backgroundvideorecorder.core.permissions

/**
 * Encapsulates the results for the required recording permissions.
 */
data class PermissionResult(
    val camera: PermissionState,
    val audio: PermissionState
)
