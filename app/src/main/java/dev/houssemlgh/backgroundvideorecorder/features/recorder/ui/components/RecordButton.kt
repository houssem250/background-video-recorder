package dev.houssemlgh.backgroundvideorecorder.features.recorder.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import dev.houssemlgh.backgroundvideorecorder.ui.theme.BackgroundVideoRecorderTheme
import dev.houssemlgh.backgroundvideorecorder.ui.theme.PrimaryGreen

@Composable
fun RecordButton(
    isRecording: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(100.dp)
            .clip(CircleShape)
            .background(PrimaryGreen.copy(alpha = 0.2f))
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .size(70.dp)
                .clip(CircleShape)
                .background(PrimaryGreen),
            contentAlignment = Alignment.Center
        ) {
            if (!isRecording) {
                Icon(
                    imageVector = Icons.Default.PlayArrow,
                    contentDescription = "Start Recording",
                    tint = Color.White,
                    modifier = Modifier.size(40.dp)
                )
            } else {
                // Square for stop icon
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .background(Color.White)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RecordButtonPreview() {
    BackgroundVideoRecorderTheme {
        RecordButton(
            isRecording = false,
            onClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun RecordButtonRecordingPreview() {
    BackgroundVideoRecorderTheme {
        RecordButton(
            isRecording = true,
            onClick = {}
        )
    }
}
