package com.example.domain.model

enum class Difficulty { EASY, MEDIUM, HARD }

data class FlashCardModel(
    val id: String,
    val patternName: String,
    val category: String,
    val difficulty: Difficulty,
    val explanation: String,
    val recognitionSignals: List<String>,
    val realWorldAnalogy: String,
    val exampleProblem: String,
    val isMastered: Boolean = false,
)
