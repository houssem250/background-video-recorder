/**
 * Manages all permission-related operations for the application.
 * Acts as a central point for checking and requesting necessary permissions.
 */
package dev.houssemlgh.backgroundvideorecorder.core.permissions

class PermissionManager(
    private val cameraPermissionHandler:
    CameraPermissionHandler,

    private val audioPermissionHandler:
    AudioPermissionHandler
) {

    fun hasRequiredPermissions(): Boolean {

        return cameraPermissionHandler.isGranted() &&
                audioPermissionHandler.isGranted()
    }
}