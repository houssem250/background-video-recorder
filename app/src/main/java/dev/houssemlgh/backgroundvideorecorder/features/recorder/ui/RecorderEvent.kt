package dev.houssemlgh.backgroundvideorecorder.features.recorder.ui

/**
 * Events sent from the Recorder UI to the ViewModel.
 */
sealed interface RecorderEvent {
    data object StartRecording : RecorderEvent
    data object StopRecording : RecorderEvent
    data object RequestPermissions : RecorderEvent
}
