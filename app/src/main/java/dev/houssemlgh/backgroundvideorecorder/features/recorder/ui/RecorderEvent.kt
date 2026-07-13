package dev.houssemlgh.backgroundvideorecorder.features.recorder.ui

/**
 * Events sent from the Recorder UI to the ViewModel.
 */
sealed interface RecorderEvent {
    data object StartRecording : RecorderEvent
    data object StopRecording : RecorderEvent
    data object PauseRecording : RecorderEvent
    data object ResumeRecording : RecorderEvent
    data object RequestPermissions : RecorderEvent
    data class OnPermissionsResult(
        val cameraGranted: Boolean,
        val audioGranted: Boolean,
        val notificationGranted: Boolean
    ) : RecorderEvent
}
