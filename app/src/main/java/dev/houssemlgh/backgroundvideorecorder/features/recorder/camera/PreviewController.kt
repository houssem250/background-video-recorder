package dev.houssemlgh.backgroundvideorecorder.features.recorder.camera

import android.content.Context
import androidx.camera.core.CameraSelector
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.core.content.ContextCompat
import androidx.lifecycle.LifecycleOwner
import dev.houssemlgh.backgroundvideorecorder.core.utils.Logger

/**
 * Controller responsible for managing the camera preview UI.
 *
 * This class has two responsibilities:
 * 1. Managing the [PreviewView] and its surface provider connection.
 * 2. Binding a Preview-only camera session for idle (non-recording) state.
 *
 * During recording, the [RecordingForegroundService] owns the camera binding.
 * This controller only reconnects the surface provider so the Activity can
 * display the frames that the Service-owned Preview use case produces.
 */
class PreviewController(
    private val context: Context
) {
    private var previewView: PreviewView? = null
    private var preview: Preview? = null

    /**
     * Creates and returns a [PreviewView] for the camera preview.
     */
    fun createPreviewView(): PreviewView {
        Logger.d("Creating PreviewView")
        previewView = PreviewView(context)
        return previewView!!
    }

    /**
     * Returns the [Preview] use case, creating it if necessary.
     */
    fun getPreview(): Preview {
        return preview ?: Preview.Builder().build().also {
            preview = it
        }
    }

    /**
     * Sets the surface provider for the preview using the current PreviewView.
     * Call this when the Activity is visible and wants to display camera frames,
     * regardless of who owns the camera binding (Activity or Service).
     */
    fun setSurfaceProvider() {
        previewView?.let { view ->
            Logger.d("Setting surface provider on PreviewView")
            getPreview().setSurfaceProvider(view.surfaceProvider)
        }
    }

    /**
     * Clears the surface provider so the preview stops displaying frames.
     * The camera binding remains intact — only the display is disconnected.
     */
    fun clearSurfaceProvider() {
        Logger.d("Clearing surface provider")
        getPreview().setSurfaceProvider(null)
    }

    /**
     * Binds ONLY the Preview use case to the Activity's lifecycle.
     * Used when the app is idle (not recording) to show a live camera feed.
     *
     * During recording, the Service takes over camera ownership and this method
     * should NOT be called.
     *
     * @param lifecycleOwner The Activity's lifecycle owner.
     */
    fun bindPreviewOnly(lifecycleOwner: LifecycleOwner) {
        Logger.d("Binding Preview-only to Activity lifecycle")
        val providerFuture = ProcessCameraProvider.getInstance(context)

        providerFuture.addListener({
            try {
                val cameraProvider = providerFuture.get()
                val previewInstance = getPreview()

                // Connect surface provider before binding
                previewView?.let { view ->
                    previewInstance.setSurfaceProvider(view.surfaceProvider)
                }

                cameraProvider.unbindAll()
                cameraProvider.bindToLifecycle(
                    lifecycleOwner,
                    CameraSelector.DEFAULT_BACK_CAMERA,
                    previewInstance
                )
                Logger.d("Preview-only bound to Activity lifecycle successfully")
            } catch (e: Exception) {
                Logger.e("Failed to bind Preview-only", e)
            }
        }, ContextCompat.getMainExecutor(context))
    }
}
