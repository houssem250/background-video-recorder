package dev.houssemlgh.backgroundvideorecorder.navigation

sealed class Screen(val route: String) {
    data object Home : Screen("home")
    data object Recorder : Screen("recorder")
    data object Gallery : Screen("gallery")
    data object Settings : Screen("settings")
}
