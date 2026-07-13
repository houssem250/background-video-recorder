package dev.houssemlgh.backgroundvideorecorder.services.recording

import android.content.Intent
import android.os.IBinder
import androidx.camera.core.CameraSelector
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.core.content.ContextCompat
import androidx.lifecycle.LifecycleService
import dev.houssemlgh.backgroundvideorecorder.core.app.RecorderApplication
import dev.houssemlgh.backgroundvideorecorder.core.utils.Logger

/**
 * Foreground service that keeps the recording process alive when the app is in the background.
 */
class RecordingForegroundService : LifecycleService() {

    private lateinit var notificationManager: RecordingNotificationManager

    override fun onCreate() {
        super.onCreate()
        notificationManager = RecordingNotificationManager(this)
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        super.onStartCommand(intent, flags, startId)
        startForeground(
            RecordingServiceConstants.NOTIFICATION_ID,
            notificationManager.buildRecordingNotification()
        )

        val action = intent?.getStringExtra(RecordingServiceConstants.ACTION_KEY)
        handleAction(action)

        return START_STICKY
    }

    private fun handleAction(action: String?) {
        Logger.d("Service Action = $action")

        val container = (application as RecorderApplication).container
        val recordingController = container.recordingController

        when (action) {
            RecordingServiceAction.START.name -> {
                Logger.d("Start requested")
                bindCameraAndStartRecording()
            }
            RecordingServiceAction.STOP.name -> {
                Logger.d("Stop requested")
                recordingController.stopRecording()
                stopSelf()
            }
        }
    }

    private fun bindCameraAndStartRecording() {
        val container = (application as RecorderApplication).container
        val recordingController = container.recordingController
        val previewController = container.previewController

        val providerFuture = ProcessCameraProvider.getInstance(this)
        providerFuture.addListener({
            try {
                val cameraProvider = providerFuture.get()

                val videoCapture = recordingController.getVideoCapture()
                val preview = previewController.getPreview()

                Logger.d("Service binding BOTH Preview and VideoCapture")
                cameraProvider.unbindAll()
                cameraProvider.bindToLifecycle(
                    this,
                    CameraSelector.DEFAULT_BACK_CAMERA,
                    preview,
                    videoCapture
                )
                
                // Connect surface if Activity is already visible
                previewController.setSurfaceProvider()

                Logger.d("Recording starting via service")
                recordingController.startRecording(
                    context = this,
                    onStarted = { container.recordingSessionManager.start() },
                    onStopped = { container.recordingSessionManager.stop() }
                )

            } catch (e: Exception) {
                Logger.e("Failed to bind camera to service", e)
            }
        }, ContextCompat.getMainExecutor(this))
    }

    override fun onBind(intent: Intent): IBinder? {
        super.onBind(intent)
        return null
    }
}
