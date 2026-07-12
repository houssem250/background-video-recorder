package dev.houssemlgh.backgroundvideorecorder.domain.repository

import dev.houssemlgh.backgroundvideorecorder.domain.model.UserSettings

/**
 * Interface defining the operations for managing user settings.
 */
interface SettingsRepository {

    /**
     * Retrieves the current user settings.
     */
    suspend fun getSettings(): UserSettings

    /**
     * Persists the provided user settings.
     */
    suspend fun saveSettings(settings: UserSettings)
}
