/**
 * Centralized logging utility for the application.
 * Provides a consistent way to log messages with a predefined tag.
 *
 * Usage: Logger.d("Recording started")
 */
package dev.houssemlgh.backgroundvideorecorder.core.utils

import android.util.Log

object Logger {

    private const val DEFAULT_TAG = "BVR"

    fun d(message: String) {
        Log.d(DEFAULT_TAG, message)
    }

    fun i(message: String) {
        Log.i(DEFAULT_TAG, message)
    }

    fun w(message: String) {
        Log.w(DEFAULT_TAG, message)
    }

    fun e(message: String, throwable: Throwable? = null) {
        Log.e(DEFAULT_TAG, message, throwable)
    }
}
