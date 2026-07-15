package dev.houssemlgh.backgroundvideorecorder.domain.repository

import dev.houssemlgh.backgroundvideorecorder.domain.model.UserSettings

/**
 * Interface defining the domain-level contract for user preference management.
 *
 * This repository manages the retrieval and persistence of application settings,
 * shielding the domain layer from specific storage implementations like DataStore or SharedPreferences.
 */
interface SettingsRepository {

    /**
     * Fetches the current user configuration.
     * @return A [UserSettings] object reflecting active preferences.
     */
    suspend fun getSettings(): UserSettings

    /**
     * Updates and persists the user configuration.
     * @param settings The new [UserSettings] to be saved.
     */
    suspend fun saveSettings(settings: UserSettings)
}
