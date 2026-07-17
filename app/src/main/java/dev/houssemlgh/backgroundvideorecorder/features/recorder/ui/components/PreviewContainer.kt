package dev.houssemlgh.backgroundvideorecorder.features.recorder.ui.components

import androidx.camera.view.PreviewView
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.houssemlgh.backgroundvideorecorder.domain.model.RecordingStatus
import dev.houssemlgh.backgroundvideorecorder.features.recorder.camera.CameraPreview
import dev.houssemlgh.backgroundvideorecorder.ui.theme.BackgroundVideoRecorderTheme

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

@Preview(showBackground = true)
@Composable
fun PreviewContainerRecordingPreview() {
    BackgroundVideoRecorderTheme {
        val context = LocalContext.current
        val previewView = remember { PreviewView(context) }
        PreviewContainer(
            previewView = previewView,
            recordingStatus = RecordingStatus.RECORDING,
            recordingTime = "00:05",
            modifier = Modifier.fillMaxSize()
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewContainerIdlePreview() {
    BackgroundVideoRecorderTheme {
        val context = LocalContext.current
        val previewView = remember { PreviewView(context) }
        PreviewContainer(
            previewView = previewView,
            recordingStatus = RecordingStatus.IDLE,
            recordingTime = "00:00",
            modifier = Modifier.fillMaxSize()
        )
    }
}
