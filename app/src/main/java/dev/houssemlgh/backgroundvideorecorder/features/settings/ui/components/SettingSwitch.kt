package dev.houssemlgh.backgroundvideorecorder.features.settings.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import dev.houssemlgh.backgroundvideorecorder.ui.theme.BackgroundVideoRecorderTheme
import dev.houssemlgh.backgroundvideorecorder.ui.theme.PrimaryGreen
import dev.houssemlgh.backgroundvideorecorder.ui.theme.TextSecondary

@Composable
fun SettingSwitch(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary
            )
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = PrimaryGreen,
                checkedTrackColor = PrimaryGreen.copy(alpha = 0.5f)
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
fun SettingSwitchCheckedPreview() {
    BackgroundVideoRecorderTheme {
        Surface {
            SettingSwitch(
                title = "Notification",
                subtitle = "Show notification when recording",
                checked = true,
                onCheckedChange = {}
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SettingSwitchUncheckedPreview() {
    BackgroundVideoRecorderTheme {
        Surface {
            SettingSwitch(
                title = "Vibration",
                subtitle = "Vibrate when recording starts/stops",
                checked = false,
                onCheckedChange = {}
            )
        }
    }
}
