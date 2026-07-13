package dev.houssemlgh.backgroundvideorecorder.features.recorder.ui

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import dev.houssemlgh.backgroundvideorecorder.core.app.RecorderApplication

/**
 * Factory for creating [RecorderViewModel] with its dependencies.
 */
class RecorderViewModelFactory(private val application: Application) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val container = (application as RecorderApplication).container
        return RecorderViewModel(
            container.startRecordingUseCase,
            container.stopRecordingUseCase,
            container.pauseRecordingUseCase,
            container.resumeRecordingUseCase,
            container.permissionManager,
            container.recordingManager
        ) as T
    }
}
