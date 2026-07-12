package dev.houssemlgh.backgroundvideorecorder.di

import android.content.Context
import dev.houssemlgh.backgroundvideorecorder.domain.usecase.StartRecordingUseCase
import dev.houssemlgh.backgroundvideorecorder.domain.usecase.StopRecordingUseCase
import dev.houssemlgh.backgroundvideorecorder.features.recorder.recording.RecordingManager
import dev.houssemlgh.backgroundvideorecorder.services.recording.RecordingServiceController

/**
 * Manual dependency injection container for the application.
 */
class AppContainer(private val context: Context) {

    private val serviceController = RecordingServiceController(context)

    val recordingManager = RecordingManager(serviceController)

    val startRecordingUseCase = StartRecordingUseCase(recordingManager)
    val stopRecordingUseCase = StopRecordingUseCase(recordingManager)
}
