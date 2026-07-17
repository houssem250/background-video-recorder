package dev.houssemlgh.backgroundvideorecorder.features.recorder.ui.components

import androidx.camera.view.PreviewView
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.houssemlgh.backgroundvideorecorder.domain.model.RecordingStatus
import dev.houssemlgh.backgroundvideorecorder.features.recorder.camera.CameraPreview

@Composable
fun PreviewContainer(
    previewView: PreviewView,
    recordingStatus: RecordingStatus,
    recordingTime: String,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier) {
        CameraPreview(
            previewView = previewView,
            modifier = Modifier.fillMaxSize()
        )

        if (recordingStatus == RecordingStatus.RECORDING || recordingStatus == RecordingStatus.PAUSED) {
            RecordingStatusBar(
                status = recordingStatus,
                time = recordingTime,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(16.dp)
            )
        }
    }
}
