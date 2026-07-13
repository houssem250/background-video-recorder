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
 * Foreground service that owns the camera binding during recording.
 *
 * When recording starts, this service:
 * 1. Calls [ProcessCameraProvider.unbindAll] to release the Activity's idle preview binding.
 * 2. Binds BOTH [Preview] + [VideoCapture] to the Service's lifecycle.
 * 3. Reconnects the surface provider so the Activity still sees live frames.
 * 4. Starts the actual recording via [RecordingController].
 *
 * When recording stops, the service stops itself, which destroys the Service lifecycle
 * and automatically unbinds the camera. The Activity then rebinds for idle preview.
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
            notificationManager.buildRecordingNotification(isPaused = false)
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
            RecordingServiceAction.PAUSE.name -> {
                Logger.d("Pause requested")
                recordingController.pauseRecording()
            }
            RecordingServiceAction.RESUME.name -> {
                Logger.d("Resume requested")
                recordingController.resumeRecording()
            }
        }
    }

    /**
     * Takes ownership of the camera by binding both Preview and VideoCapture
     * to this Service's lifecycle.
     *
     * Flow:
     * 1. unbindAll() — releases the Activity's idle preview binding
     * 2. bindToLifecycle(this, Preview + VideoCapture) — Service owns camera
     * 3. setSurfaceProvider() — Activity's PreviewView reconnects to see frames
     * 4. startRecording() — begins capturing video
     */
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

                // Step 1: Release whatever was bound before (Activity's idle preview)
                Logger.d("Service: unbinding all existing camera use cases")
                cameraProvider.unbindAll()

                // Step 2: Bind both Preview + VideoCapture to the Service's lifecycle
                Logger.d("Service: binding Preview + VideoCapture to Service lifecycle")
                cameraProvider.bindToLifecycle(
                    this,
                    CameraSelector.DEFAULT_BACK_CAMERA,
                    preview,
                    videoCapture
                )

                // Step 3: Reconnect the Activity's PreviewView surface provider
                // so the Activity can see the frames produced by the Service-owned Preview
                Logger.d("Service: reconnecting surface provider for Activity display")
                previewController.setSurfaceProvider()

                // Step 4: Start the actual recording
                Logger.d("Service: starting recording")
                recordingController.startRecording(
                    context = this,
                    onStarted = {
                        container.recordingSessionManager.start()
                        updateNotification(isPaused = false)
                    },
                    onStopped = {
                        container.recordingSessionManager.stop()
                    },
                    onPaused = {
                        container.recordingSessionManager.pause()
                        updateNotification(isPaused = true)
                    },
                    onResume = {
                        container.recordingSessionManager.resume()
                        updateNotification(isPaused = false)
                    },
                    onDurationUpdated = { durationSeconds ->
                        container.recordingSessionManager.updateDuration(durationSeconds)
                    }
                )

            } catch (e: Exception) {
                Logger.e("Failed to bind camera to service", e)
            }
        }, ContextCompat.getMainExecutor(this))
    }

    private fun updateNotification(isPaused: Boolean) {
        val manager = getSystemService(NOTIFICATION_SERVICE) as android.app.NotificationManager
        val notification = notificationManager.buildRecordingNotification(isPaused)
        manager.notify(RecordingServiceConstants.NOTIFICATION_ID, notification)
    }

    override fun onBind(intent: Intent): IBinder? {
        super.onBind(intent)
        return null
    }
}
