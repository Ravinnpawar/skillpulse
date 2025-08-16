package com.vibe.skillpulse.domain.model

data class Course(
    val id: String,
    val title: String,
    val description: String,
    val skillArea: String,
    val xpReward: Int,
    val estimatedTime: Int, // in minutes
    val difficulty: Difficulty,
    val isCompleted: Boolean = false,
    val isRecommended: Boolean = false,
    val aiRelevanceScore: Float = 0f,
    val createdAt: Long = System.currentTimeMillis()
) {
    val formattedTime: String
        get() = when {
            estimatedTime < 60 -> "${estimatedTime}m"
            else -> "${estimatedTime / 60}h ${estimatedTime % 60}m"
        }
}

enum class Difficulty {
    BEGINNER, INTERMEDIATE, ADVANCED
}

