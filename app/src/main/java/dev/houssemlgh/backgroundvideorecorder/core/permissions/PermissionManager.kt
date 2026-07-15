package dev.houssemlgh.backgroundvideorecorder.core.permissions

/**
 * Manages all permission-related operations for the application.
 */
class PermissionManager(
    private val cameraHandler: CameraPermissionHandler,
    private val audioHandler: AudioPermissionHandler
) {

    /**
     * Checks if both camera and audio permissions are granted.
     */
    fun hasRecordingPermissions(): Boolean {
        return cameraHandler.isGranted() && audioHandler.isGranted()
    }
}
