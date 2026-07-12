package dev.houssemlgh.backgroundvideorecorder.domain.usecase

import dev.houssemlgh.backgroundvideorecorder.domain.model.UserSettings
import dev.houssemlgh.backgroundvideorecorder.domain.repository.SettingsRepository

/**
 * Use case for saving user settings.
 */
class SaveSettingsUseCase(
    private val settingsRepository: SettingsRepository
) {

    suspend operator fun invoke(settings: UserSettings) {
        settingsRepository.saveSettings(settings)
    }
}
