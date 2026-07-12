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
 * Real implementation of CameraController using CameraX.
 */
class CameraController(
    private val context: Context
) {

    private var previewView: PreviewView? = null

    /**
     * Creates and returns a [PreviewView] for the camera preview.
     */
    fun createPreviewView(): PreviewView {
        Logger.d("Creating PreviewView")
        previewView = PreviewView(context)
        return previewView!!
    }

    /**
     * Starts the camera preview and binds it to the provided [lifecycleOwner].
     */
    fun startPreview(
        lifecycleOwner: LifecycleOwner
    ) {
        Logger.d("Starting camera preview")
        val providerFuture = ProcessCameraProvider.getInstance(context)

        providerFuture.addListener({
            try {
                val cameraProvider = providerFuture.get()

                val preview = Preview.Builder()
                    .build()

                previewView?.post {
                    try {
                        preview.setSurfaceProvider(previewView?.surfaceProvider)

                        cameraProvider.unbindAll()
                        cameraProvider.bindToLifecycle(
                            lifecycleOwner,
                            CameraSelector.DEFAULT_BACK_CAMERA,
                            preview
                        )
                        Logger.d("Camera bound successfully")
                    } catch (e: Exception) {
                        Logger.e("Camera bind failed inside post", e)
                    }
                }
            } catch (e: Exception) {
                Logger.e("Camera bind failed", e)
            }
        }, ContextCompat.getMainExecutor(context))
    }
}
