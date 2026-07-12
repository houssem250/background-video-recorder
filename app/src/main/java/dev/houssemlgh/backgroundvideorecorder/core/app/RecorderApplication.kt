/*
Purpose:

Application startup.
Initialize global components.
 */

/*
Add to manifest
<application
    android:name=".core.app.RecorderApplication"
    ...
/>
 */

package dev.houssemlgh.backgroundvideorecorder.core.app

import android.app.Application

class RecorderApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        initializeLogger()
        initializeNotifications()
    }

    private fun initializeLogger() {

    }

    private fun initializeNotifications() {

    }
}