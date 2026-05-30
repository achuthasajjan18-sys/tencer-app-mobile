package com.example.ui.doubt

import android.net.Uri
import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.local.entity.DoubtHistoryEntity
import com.example.data.mock.MockDoubtData
import com.example.data.repository.DoubtRepository
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class DoubtMessage(
    val sender: String, // "User" or "AI"
    val text: String,
    val timestamp: Long = System.currentTimeMillis()
)

class DoubtViewModel(private val doubtRepository: DoubtRepository) : ViewModel() {

    private val _messages = MutableStateFlow<List<DoubtMessage>>(
        listOf(
            DoubtMessage("AI", "Hello! I am your AI Doubt assistant. Ask me anything about DSA patterns, or select one from the categories.")
        )
    )
    val messages: StateFlow<List<DoubtMessage>> = _messages.asStateFlow()

    private val _isTyping = MutableStateFlow(false)
    val isTyping: StateFlow<Boolean> = _isTyping.asStateFlow()

    private val _proactiveBanner = MutableStateFlow(MockDoubtData.proactiveBanners.random())
    val proactiveBanner: StateFlow<String> = _proactiveBanner.asStateFlow()

    // Real OCR States
    private val _ocrIsProcessing = MutableStateFlow(false)
    val ocrIsProcessing: StateFlow<Boolean> = _ocrIsProcessing.asStateFlow()

    private val _ocrCapturedImageUri = MutableStateFlow<Uri?>(null)
    val ocrCapturedImageUri: StateFlow<Uri?> = _ocrCapturedImageUri.asStateFlow()

    private val _ocrExtractedText = MutableStateFlow<String?>(null)
    val ocrExtractedText: StateFlow<String?> = _ocrExtractedText.asStateFlow()

    private val _ocrError = MutableStateFlow<String?>(null)
    val ocrError: StateFlow<String?> = _ocrError.asStateFlow()

    private val _ocrDoubtSubmitted = MutableStateFlow(false)
    val ocrDoubtSubmitted: StateFlow<Boolean> = _ocrDoubtSubmitted.asStateFlow()

    // ML Kit vision Text Recognizer client instance
    private val recognizer by lazy { TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS) }

    // Database history
    val history: StateFlow<List<DoubtHistoryEntity>> = doubtRepository.allHistory
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun dismissBanner() {
        _proactiveBanner.value = ""
    }

    fun processImage(uri: Uri, context: Context) {
        _ocrIsProcessing.value = true
        _ocrExtractedText.value = ""
        _ocrError.value = null
        _ocrCapturedImageUri.value = uri
        _ocrDoubtSubmitted.value = false

        try {
            val inputImage = InputImage.fromFilePath(context, uri)
            recognizer.process(inputImage)
                .addOnSuccessListener { visionText ->
                    val extracted = visionText.text.trim()
                    _ocrIsProcessing.value = false
                    _ocrExtractedText.value = extracted
                }
                .addOnFailureListener { exception ->
                    _ocrIsProcessing.value = false
                    _ocrError.value = "Could not read text from image. Try a clearer photo."
                }
        } catch (e: Exception) {
            _ocrIsProcessing.value = false
            _ocrError.value = "Failed to load image: ${e.message}"
        }
    }

    fun submitExtractedTextAsDoubt(text: String) {
        if (text.isNotBlank()) {
            sendMessage(text)
            _ocrDoubtSubmitted.value = true
        }
    }

    fun retakePhoto() {
        _ocrCapturedImageUri.value = null
        _ocrExtractedText.value = null
        _ocrError.value = null
        _ocrDoubtSubmitted.value = false
        _ocrIsProcessing.value = false
    }

    fun clearOcr() {
        retakePhoto()
    }

    fun sendMessage(text: String) {
        if (text.trim().isEmpty()) return

        // Add user message
        val userMsg = DoubtMessage("User", text)
        _messages.value = _messages.value + userMsg

        // Trigger AI typing
        viewModelScope.launch {
            _isTyping.value = true
            delay(1500) // Realistic typing delay

            // Locate best mock response
            val lowerText = text.lowercase()
            var matchedResponse = ""
            for ((key, value) in MockDoubtData.responses) {
                if (lowerText.contains(key)) {
                    matchedResponse = value
                    break
                }
            }

            if (matchedResponse.isEmpty()) {
                matchedResponse = "To analyze '$text', let's recall the standard criteria. Most DSA pattern issues can be resolved by analyzing standard indicators: contiguous subarrays usually point to Sliding Window, sorted sequences relate to Two Pointers, and deep relationships indicate Recursion/DFS. What specific constraints does your problem define?"
            }

            val aiMsg = DoubtMessage("AI", matchedResponse)
            _messages.value = _messages.value + aiMsg
            _isTyping.value = false

            // Save to database history
            doubtRepository.saveDoubt(
                question = text,
                answer = matchedResponse,
                patternTag = determinePatternTag(text)
            )
        }
    }

    private fun determinePatternTag(text: String): String {
        val lower = text.lowercase()
        return when {
            lower.contains("window") -> "Sliding Window"
            lower.contains("pointer") -> "Two Pointers"
            lower.contains("recursion") || lower.contains("base") -> "Recursion"
            lower.contains("bfs") -> "BFS Traversal"
            lower.contains("dfs") -> "DFS Traversal"
            lower.contains("dynamic") || lower.contains("dp") -> "Dynamic Programming"
            else -> "General DSA"
        }
    }

    fun deleteHistoryItem(id: String) {
        viewModelScope.launch {
            doubtRepository.deleteDoubtById(id)
        }
    }

    class Factory(private val repository: DoubtRepository) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(DoubtViewModel::class.java)) {
                @Suppress("UNCHECKED_CAST")
                return DoubtViewModel(repository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
