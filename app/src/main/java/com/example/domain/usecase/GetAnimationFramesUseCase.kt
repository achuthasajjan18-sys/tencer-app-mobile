package com.example.domain.usecase

import com.example.data.mock.MockAnimationData
import com.example.domain.model.AnimationPatternModel

class GetAnimationFramesUseCase {
    operator fun invoke(): List<AnimationPatternModel> {
        return MockAnimationData.patterns
    }

    fun getPatternById(id: String): AnimationPatternModel? {
        return MockAnimationData.patterns.find { it.id == id }
    }
}
