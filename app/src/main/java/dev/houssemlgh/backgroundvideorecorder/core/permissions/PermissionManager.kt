/*
Purpose:

Facade over all permissions.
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