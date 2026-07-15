/**
 * Specifically handles camera permission checks.
 */
package dev.houssemlgh.backgroundvideorecorder.core.permissions

import android.content.Context
import android.content.pm.PackageManager
import androidx.core.content.ContextCompat

class CameraPermissionHandler(
    private val context: Context
) {

    fun isGranted(): Boolean {

        return ContextCompat.checkSelfPermission(
            context,
            android.Manifest.permission.CAMERA
        ) == PackageManager.PERMISSION_GRANTED
    }
}