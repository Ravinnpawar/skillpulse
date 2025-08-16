package com.vibe.skillpulse.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "courses")
data class CourseEntity(
    @PrimaryKey
    val id: String,
    val title: String,
    val description: String,
    val skillArea: String,
    val xpReward: Int,
    val estimatedTime: Int, // in minutes
    val difficulty: String, // BEGINNER, INTERMEDIATE, ADVANCED
    val isCompleted: Boolean = false,
    val isRecommended: Boolean = false,
    val aiRelevanceScore: Float = 0f,
    val createdAt: Long = System.currentTimeMillis()
)

