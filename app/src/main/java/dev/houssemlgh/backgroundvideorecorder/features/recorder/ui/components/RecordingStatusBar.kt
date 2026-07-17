package dev.houssemlgh.backgroundvideorecorder.features.recorder.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.houssemlgh.backgroundvideorecorder.domain.model.RecordingStatus
import dev.houssemlgh.backgroundvideorecorder.ui.theme.BackgroundVideoRecorderTheme

@Composable
fun RecordingStatusBar(
    status: RecordingStatus,
    time: String,
    modifier: Modifier = Modifier
) {
    val isPaused = status == RecordingStatus.PAUSED
    val infiniteTransition = rememberInfiniteTransition(label = "recording_indicator")
    val alpha by if (isPaused) {
        remember { mutableStateOf(1f) }
    } else {
        infiniteTransition.animateFloat(
            initialValue = 1f,
            targetValue = 0.2f,
            animationSpec = infiniteRepeatable(
                animation = tween(1000, easing = LinearEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "alpha"
        )
    }

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(8.dp),
        color = Color.Black.copy(alpha = 0.6f),
        contentColor = Color.White
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Red/Yellow dot
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .graphicsLayer(alpha = alpha)
                    .background(
                        color = if (isPaused) Color.Yellow else Color.Red,
                        shape = CircleShape
                    )
            )
            Text(
                text = if (isPaused) "PAUSED | $time" else "REC | $time",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun RecordingStatusBarPreview() {
    BackgroundVideoRecorderTheme {
        RecordingStatusBar(
            status = RecordingStatus.RECORDING,
            time = "00:00:42"
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun RecordingStatusBarPausedPreview() {
    BackgroundVideoRecorderTheme {
        RecordingStatusBar(
            status = RecordingStatus.PAUSED,
            time = "00:01:23"
        )
    }
}
