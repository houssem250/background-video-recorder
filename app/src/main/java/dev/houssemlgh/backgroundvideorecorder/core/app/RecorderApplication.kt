/**
 * Application entry point for the Background Video Recorder.
 * Responsible for initializing global components and services.
 */
package dev.houssemlgh.backgroundvideorecorder.core.app

import android.app.Application

class RecorderApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        initializeLogger()
        initializeNotifications()
    }

    /**
     * Configures the logging utility for the application.
     */
    private fun initializeLogger() {

    }

    /**
     * Initializes notification channels required for background recording.
     */
    private fun initializeNotifications() {

    }
}