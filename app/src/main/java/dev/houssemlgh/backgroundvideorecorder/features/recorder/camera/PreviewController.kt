package dev.houssemlgh.backgroundvideorecorder.features.recorder.camera

import android.content.Context
import androidx.camera.core.CameraSelector
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.video.VideoCapture
import androidx.camera.video.Recorder
import androidx.camera.view.PreviewView
import androidx.core.content.ContextCompat
import androidx.lifecycle.LifecycleOwner
import dev.houssemlgh.backgroundvideorecorder.core.utils.Logger

/**
 * Controller responsible for managing the camera preview UI.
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
     */
    fun setSurfaceProvider() {
        previewView?.let { view ->
            getPreview().setSurfaceProvider(view.surfaceProvider)
        }
    }

    /**
     * Starts the camera preview and binds it to the provided lifecycle.
     * Optionally takes a [VideoCapture] use case to bind it alongside the preview.
     */
    fun startPreview(
        lifecycleOwner: LifecycleOwner,
        videoCapture: VideoCapture<Recorder>? = null
    ) {
        Logger.d("Starting camera preview")
        val providerFuture = ProcessCameraProvider.getInstance(context)

        providerFuture.addListener({
            try {
                val cameraProvider = providerFuture.get()

                val previewInstance = getPreview()

                previewView?.post {
                    try {
                        previewInstance.setSurfaceProvider(previewView?.surfaceProvider)

                        cameraProvider.unbindAll()

                        val useCases = mutableListOf<androidx.camera.core.UseCase>(previewInstance)
                        videoCapture?.let { useCases.add(it) }

                        cameraProvider.bindToLifecycle(
                            lifecycleOwner,
                            CameraSelector.DEFAULT_BACK_CAMERA,
                            *useCases.toTypedArray()
                        )
                        Logger.d("Camera bound successfully with ${useCases.size} use cases (Preview + ${if (videoCapture != null) "Video" else "None"})")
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
