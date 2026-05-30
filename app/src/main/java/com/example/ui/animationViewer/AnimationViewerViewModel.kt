package com.example.ui.animationViewer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.domain.model.AnimationPatternModel
import com.example.domain.usecase.GetAnimationFramesUseCase
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class AnimationViewerUiState(
    val patterns: List<AnimationPatternModel> = emptyList(),
    val selectedCategory: String = "All",
    val searchQuery: String = ""
)

data class AnimationDetailUiState(
    val pattern: AnimationPatternModel? = null,
    val currentFrame: Int = 0,
    val totalFrames: Int = 0,
    val isPlaying: Boolean = false,
    val speed: Float = 1f,
    val currentVariables: Map<String, Any> = emptyMap(),
    val frameDescription: String = ""
)

class AnimationViewerViewModel(
    private val getAnimationFramesUseCase: GetAnimationFramesUseCase
) : ViewModel() {

    // List view states
    private val _selectedCategory = MutableStateFlow("All")
    private val _searchQuery = MutableStateFlow("")

    val listUiState: StateFlow<AnimationViewerUiState> = combine(
        _selectedCategory,
        _searchQuery
    ) { category, query ->
        val rawList = getAnimationFramesUseCase()
        val filteredList = rawList.filter { pattern ->
            val matchesCategory = category == "All" || pattern.category.equals(category, ignoreCase = true)
            val matchesQuery = query.isEmpty() || pattern.name.contains(query, ignoreCase = true) || pattern.description.contains(query, ignoreCase = true)
            matchesCategory && matchesQuery
        }
        AnimationViewerUiState(
            patterns = filteredList,
            selectedCategory = category,
            searchQuery = query
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = AnimationViewerUiState()
    )

    // Player detail states
    private val _activePattern = MutableStateFlow<AnimationPatternModel?>(null)
    private val _currentFrame = MutableStateFlow(0)
    private val _isPlaying = MutableStateFlow(false)
    private val _speed = MutableStateFlow(1f)

    val detailUiState: StateFlow<AnimationDetailUiState> = combine(
        _activePattern,
        _currentFrame,
        _isPlaying,
        _speed
    ) { pattern, frame, playing, spd ->
        if (pattern == null) {
            AnimationDetailUiState()
        } else {
            val total = pattern.frames.size
            // Clamp frame bounds
            val safeFrameIdx = frame.coerceIn(0, (total - 1).coerceAtLeast(0))
            val currentFrameObj = if (safeFrameIdx in pattern.frames.indices) pattern.frames[safeFrameIdx] else null

            AnimationDetailUiState(
                pattern = pattern,
                currentFrame = safeFrameIdx,
                totalFrames = total,
                isPlaying = playing,
                speed = spd,
                currentVariables = currentFrameObj?.variables ?: emptyMap(),
                frameDescription = currentFrameObj?.description ?: "Initial state"
            )
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = AnimationDetailUiState()
    )

    private var playbackJob: Job? = null

    fun selectCategory(category: String) {
        _selectedCategory.value = category
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun loadPattern(patternId: String) {
        val pattern = getAnimationFramesUseCase.getPatternById(patternId)
        _activePattern.value = pattern
        _currentFrame.value = 0
        _isPlaying.value = false
        stopPlayback()
    }

    fun togglePlayback() {
        val playing = !_isPlaying.value
        _isPlaying.value = playing
        if (playing) {
            startPlayback()
        } else {
            stopPlayback()
        }
    }

    private fun startPlayback() {
        playbackJob?.cancel()
        playbackJob = viewModelScope.launch {
            while (_isPlaying.value) {
                val state = detailUiState.value
                val baseDelay = 3000L // 3 seconds base step
                val actualDelay = (baseDelay / _speed.value).toLong()
                
                delay(actualDelay)

                if (_currentFrame.value < state.totalFrames - 1) {
                    _currentFrame.value = _currentFrame.value + 1
                } else {
                    // Loop or complete
                    _currentFrame.value = 0
                }
            }
        }
    }

    private fun stopPlayback() {
        playbackJob?.cancel()
        playbackJob = null
    }

    fun stepForward() {
        val state = detailUiState.value
        if (_currentFrame.value < state.totalFrames - 1) {
            _currentFrame.value = _currentFrame.value + 1
        }
    }

    fun stepBackward() {
        if (_currentFrame.value > 0) {
            _currentFrame.value = _currentFrame.value - 1
        }
    }

    fun skipToBegin() {
        _currentFrame.value = 0
    }

    fun skipToEnd() {
        val state = detailUiState.value
        _currentFrame.value = (state.totalFrames - 1).coerceAtLeast(0)
    }

    fun setSpeed(spd: Float) {
        _speed.value = spd
        if (_isPlaying.value) {
            startPlayback() // recalculate delay
        }
    }

    fun seekToFrame(frameIdx: Int) {
        val state = detailUiState.value
        _currentFrame.value = frameIdx.coerceIn(0, (state.totalFrames - 1).coerceAtLeast(0))
    }

    override fun onCleared() {
        super.onCleared()
        stopPlayback()
    }

    class Factory(
        private val getAnimationFramesUseCase: GetAnimationFramesUseCase
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return AnimationViewerViewModel(getAnimationFramesUseCase) as T
        }
    }
}
