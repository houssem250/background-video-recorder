package dev.houssemlgh.backgroundvideorecorder.domain.usecase

import dev.houssemlgh.backgroundvideorecorder.domain.model.UserSettings
import dev.houssemlgh.backgroundvideorecorder.domain.repository.SettingsRepository

/**
 * Domain-level use case for updating and persisting user preferences.
 *
 * This class encapsulates the business logic for saving settings, allowing
 * the UI to perform updates through a standardized domain interface.
 *
 * @property settingsRepository The repository used to persist the settings.
 */
class SaveSettingsUseCase(
    private val settingsRepository: SettingsRepository
) {

    /**
     * Executes the saving of user configuration.
     * @param settings The new [UserSettings] to persist.
     */
    suspend operator fun invoke(settings: UserSettings) {
        settingsRepository.saveSettings(settings)
    }
}
