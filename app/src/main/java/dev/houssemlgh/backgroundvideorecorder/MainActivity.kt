package dev.houssemlgh.backgroundvideorecorder

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import dev.houssemlgh.backgroundvideorecorder.core.utils.Logger
import dev.houssemlgh.backgroundvideorecorder.navigation.AppNavigation
import dev.houssemlgh.backgroundvideorecorder.ui.theme.BackgroundVideoRecorderTheme

/**
 * Entry point of the application.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BackgroundVideoRecorderTheme {
                AppNavigation()
            }
        }
    }

    override fun onStop() {
        super.onStop()
        Logger.d("Activity onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Logger.d("Activity onDestroy")
    }
}
