package dev.houssemlgh.backgroundvideorecorder.features.recorder.ui

import android.app.Application
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import dev.houssemlgh.backgroundvideorecorder.features.recorder.camera.CameraPreview

/**
 * The main UI component for the video recorder.
 */
@Composable
fun RecorderScreen(
    viewModel: RecorderViewModel = viewModel(
        factory = RecorderViewModelFactory(LocalContext.current.applicationContext as Application)
    )
) {
    Column {
        Text(text = "Background Video Recorder")

        CameraPreview()

        Button(onClick = { viewModel.onEvent(RecorderEvent.StartRecording) }) {
            Text("Start Recording")
        }

        Button(onClick = { viewModel.onEvent(RecorderEvent.StopRecording) }) {
            Text("Stop Recording")
        }
    }
}
