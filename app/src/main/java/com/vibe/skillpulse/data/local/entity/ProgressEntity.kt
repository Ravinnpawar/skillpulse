package com.vibe.skillpulse.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "progress")
data class ProgressEntity(
    @PrimaryKey
    val id: String,
    val userId: String,
    val courseId: String,
    val progressPercentage: Float = 0f,
    val timeSpent: Int = 0, // in minutes
    val isCompleted: Boolean = false,
    val completedAt: Long? = null,
    val lastAccessedAt: Long = System.currentTimeMillis()
)

