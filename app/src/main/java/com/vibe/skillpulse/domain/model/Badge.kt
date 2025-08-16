package com.vibe.skillpulse.domain.model

data class Badge(
    val id: String,
    val name: String,
    val description: String,
    val iconUrl: String,
    val xpRequired: Int,
    val isUnlocked: Boolean = false,
    val unlockedAt: Long? = null,
    val category: BadgeCategory,
    val rarity: BadgeRarity
)

enum class BadgeCategory {
    SKILL, STREAK, ACHIEVEMENT
}

enum class BadgeRarity {
    COMMON, RARE, EPIC, LEGENDARY
}

