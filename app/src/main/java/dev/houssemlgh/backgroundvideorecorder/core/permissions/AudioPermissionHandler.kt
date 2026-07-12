package dev.houssemlgh.backgroundvideorecorder.core.permissions

import android.content.Context
import android.content.pm.PackageManager
import androidx.core.content.ContextCompat

/**
 * Specifically handles audio recording permission checks.
 */
class AudioPermissionHandler(
    private val context: Context
) {

    fun isGranted(): Boolean {

        return ContextCompat.checkSelfPermission(
            context,
            android.Manifest.permission.RECORD_AUDIO
        ) == PackageManager.PERMISSION_GRANTED
    }
}
