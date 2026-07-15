package dev.houssemlgh.backgroundvideorecorder.features.recorder.ui

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.houssemlgh.backgroundvideorecorder.core.permissions.RecorderPermissionManager
import dev.houssemlgh.backgroundvideorecorder.domain.model.RecordingStatus
import dev.houssemlgh.backgroundvideorecorder.domain.usecase.PauseRecordingUseCase
import dev.houssemlgh.backgroundvideorecorder.domain.usecase.ResumeRecordingUseCase
import dev.houssemlgh.backgroundvideorecorder.domain.usecase.StartRecordingUseCase
import dev.houssemlgh.backgroundvideorecorder.domain.usecase.StopRecordingUseCase
import dev.houssemlgh.backgroundvideorecorder.features.recorder.recording.RecordingManager
import dev.houssemlgh.backgroundvideorecorder.features.recorder.state.RecorderUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * ViewModel for the Recorder screen.
 *
 * This class orchestrates the interaction between the UI layer and the domain layer.
 * Its primary responsibilities include:
 * 1. Maintaining the UI state ([RecorderUiState]) of the recorder screen.
 * 2. Handling user actions (events) like starting/stopping recording or permission results.
 * 3. Communicating with domain Use Cases to perform business logic.
 * 4. Tracking and exposing the current permission status to the UI.
 * 5. Observing recording state changes exposed by the RecordingManager.
 */
class RecorderViewModel(
    private val startRecordingUseCase: StartRecordingUseCase,
    private val stopRecordingUseCase: StopRecordingUseCase,
    private val pauseRecordingUseCase: PauseRecordingUseCase,
    private val resumeRecordingUseCase: ResumeRecordingUseCase,
    private val permissionManager: RecorderPermissionManager,
    private val recordingManager: RecordingManager
) : ViewModel() {

    // Internal state flow to track the UI state changes.
    private val _uiState = MutableStateFlow(RecorderUiState())
    // Public state flow exposed to the UI for observation.
    val uiState: StateFlow<RecorderUiState> = _uiState

    init {
        // Initialize the permission state based on existing app permissions.
        updatePermissionState(permissionManager.hasRequiredPermissions())
        observeRecordingStatus()
    }

    private fun observeRecordingStatus() {
        viewModelScope.launch {
            recordingManager.getStatus().collect { status ->
                _uiState.update { it.copy(recordingStatus = status) }
            }
        }
        viewModelScope.launch {
            recordingManager.getRecordingTime().collect { time ->
                _uiState.update { it.copy(recordingTime = time) }
            }
        }
    }

    /**
     * Central entry point for all UI events.
     * Maps user interactions (clicks, permission responses) to specific ViewModel actions.
     *
     * @param event The interaction event sent from the UI.
     * @param context Required context for starting the recording (MediaStore operations).
     */
    fun onEvent(event: RecorderEvent, context: Context? = null) {
        when (event) {
            RecorderEvent.StartRecording -> {
                context?.let { onRecordClicked(it) }
            }
            RecorderEvent.StopRecording -> onStopClicked()
            RecorderEvent.PauseRecording -> onPauseClicked()
            RecorderEvent.ResumeRecording -> onResumeClicked()
            RecorderEvent.RequestPermissions -> {
                // Currently handled directly in the UI via the PermissionLauncher.
            }
            is RecorderEvent.OnPermissionsResult -> {
                // Update permission state when the user responds to the permission dialog.
                updatePermissionState(event.cameraGranted && event.audioGranted)
            }
        }
    }

    /**
     * Updates the UI state to reflect whether all required recording permissions are granted.
     *
     * @param granted True if all required permissions are available.
     */
    fun updatePermissionState(granted: Boolean) {
        _uiState.update { state ->
            state.copy(permissionsGranted = granted)
        }
    }

    /**
     * Triggers the [StartRecordingUseCase] and updates the local UI status to RECORDING.
     */
    private fun onRecordClicked(context: Context) {
        viewModelScope.launch {
            startRecordingUseCase(context)
            _uiState.update { it.copy(recordingStatus = RecordingStatus.RECORDING) }
        }
    }

    /**
     * Triggers the [StopRecordingUseCase] and updates the local UI status to IDLE.
     */
    private fun onStopClicked() {
        viewModelScope.launch {
            stopRecordingUseCase()
            _uiState.update { it.copy(recordingStatus = RecordingStatus.IDLE) }
        }
    }

    /**
     * Triggers the [PauseRecordingUseCase] to suspend recording.
     */
    private fun onPauseClicked() {
        viewModelScope.launch {
            pauseRecordingUseCase()
        }
    }

    /**
     * Triggers the [ResumeRecordingUseCase] to resume recording.
     */
    private fun onResumeClicked() {
        viewModelScope.launch {
            resumeRecordingUseCase()
        }
    }
}
