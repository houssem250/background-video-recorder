package dev.houssemlgh.backgroundvideorecorder.features.recorder.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.houssemlgh.backgroundvideorecorder.domain.usecase.StartRecordingUseCase
import dev.houssemlgh.backgroundvideorecorder.domain.usecase.StopRecordingUseCase
import dev.houssemlgh.backgroundvideorecorder.features.recorder.state.RecorderUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel for the Recorder screen.
 * Orchestrates the interaction between the UI and domain use cases.
 */
class RecorderViewModel(
    private val startRecordingUseCase: StartRecordingUseCase,
    private val stopRecordingUseCase: StopRecordingUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(RecorderUiState())
    val uiState: StateFlow<RecorderUiState> = _uiState

    /**
     * Handles events from the UI.
     */
    fun onEvent(event: RecorderEvent) {
        when (event) {
            RecorderEvent.StartRecording -> onRecordClicked()
            RecorderEvent.StopRecording -> onStopClicked()
            RecorderEvent.RequestPermissions -> {
                // To be implemented
            }
        }
    }

    private fun onRecordClicked() {
        viewModelScope.launch {
            startRecordingUseCase()
        }
    }

    private fun onStopClicked() {
        viewModelScope.launch {
            stopRecordingUseCase()
        }
    }
}
