package dev.houssemlgh.backgroundvideorecorder.features.recorder.camera

import dev.houssemlgh.backgroundvideorecorder.core.utils.Logger

/**
 * Abstraction layer for interacting with the camera.
 */
class CameraController {

    private var state = CameraState.CLOSED

    fun openCamera() {
        state = CameraState.OPENING
        Logger.d("Opening camera")
    }

    fun closeCamera() {
        state = CameraState.CLOSED
        Logger.d("Closing camera")
    }

    fun getState(): CameraState {
        return state
    }
}
