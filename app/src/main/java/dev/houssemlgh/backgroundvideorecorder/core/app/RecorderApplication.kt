package dev.houssemlgh.backgroundvideorecorder.core.app

import android.app.Application
import dev.houssemlgh.backgroundvideorecorder.core.notifications.NotificationChannels
import dev.houssemlgh.backgroundvideorecorder.di.AppContainer

/**
 * Application entry point for the Background Video Recorder.
 * Responsible for initializing global components and services.
 */
class RecorderApplication : Application() {

    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()

        container = AppContainer(this)
        NotificationChannels.create(this)

        initializeLogger()
    }

    /**
     * Configures the logging utility for the application.
     */
    private fun initializeLogger() {

    }
}
