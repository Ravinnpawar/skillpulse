package com.vibe.skillpulse.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "badges")
data class BadgeEntity(
    @PrimaryKey
    val id: String,
    val name: String,
    val description: String,
    val iconUrl: String,
    val xpRequired: Int,
    val isUnlocked: Boolean = false,
    val unlockedAt: Long? = null,
    val category: String, // SKILL, STREAK, ACHIEVEMENT
    val rarity: String // COMMON, RARE, EPIC, LEGENDARY
)

