package com.vibe.skillpulse.domain.model

data class User(
    val id: String,
    val name: String,
    val email: String,
    val department: String,
    val role: String,
    val profileImageUrl: String?,
    val currentXp: Int = 0,
    val level: Int = 1,
    val totalBadges: Int = 0,
    val currentStreak: Int = 0,
    val longestStreak: Int = 0,
    val createdAt: Long = System.currentTimeMillis(),
    val lastActiveAt: Long = System.currentTimeMillis()
) {
    val xpToNextLevel: Int
        get() = (level * 100) - currentXp
    
    val levelProgress: Float
        get() = (currentXp % 100) / 100f
}

