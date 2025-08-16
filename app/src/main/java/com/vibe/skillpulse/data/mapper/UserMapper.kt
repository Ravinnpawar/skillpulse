package com.vibe.skillpulse.data.mapper

import com.vibe.skillpulse.data.local.entity.UserEntity
import com.vibe.skillpulse.domain.model.User

/**
 * Extension function to convert UserEntity to User domain model
 */
fun UserEntity.toUser(): User {
    return User(
        id = id,
        name = name,
        email = email,
        department = department,
        role = role,
        profileImageUrl = profileImageUrl,
        currentXp = currentXp,
        level = level,
        totalBadges = totalBadges,
        currentStreak = currentStreak,
        longestStreak = longestStreak,
        createdAt = createdAt,
        lastActiveAt = lastActiveAt
    )
}

/**
 * Extension function to convert User domain model to UserEntity
 */
fun User.toUserEntity(): UserEntity {
    return UserEntity(
        id = id,
        name = name,
        email = email,
        department = department,
        role = role,
        profileImageUrl = profileImageUrl,
        currentXp = currentXp,
        level = level,
        totalBadges = totalBadges,
        currentStreak = currentStreak,
        longestStreak = longestStreak,
        createdAt = createdAt,
        lastActiveAt = lastActiveAt
    )
}
