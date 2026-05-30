package com.example.domain.model

enum class AnimationType { ARRAY_CANVAS, LOTTIE_TREE, LOTTIE_GRAPH }

data class AnimationPatternModel(
    val id: String,
    val name: String,
    val category: String,
    val description: String,
    val durationSeconds: Int,
    val frames: List<AnimationFrame>,
    val animationType: AnimationType,
)

data class AnimationFrame(
    val frameNumber: Int,
    val description: String,
    val variables: Map<String, Any>,
    val highlightedIndices: List<Int> = emptyList(),
    val leftPointer: Int = -1,
    val rightPointer: Int = -1,
)
