package dev.houssemlgh.backgroundvideorecorder.features.recorder.ui

import androidx.lifecycle.ViewModel
import dev.houssemlgh.backgroundvideorecorder.features.recorder.state.RecorderUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

/**
 * ViewModel for the Recorder screen.
 * Orchestrates the interaction between the UI and domain use cases.
 */
class RecorderViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(RecorderUiState())
    val uiState: StateFlow<RecorderUiState> = _uiState

    fun onRecordClicked() {
        // To be implemented
    }

    fun onStopClicked() {
        // To be implemented
    }
}
