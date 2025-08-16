package com.vibe.skillpulse.data.repository

import com.vibe.skillpulse.domain.model.User
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    fun getUserById(userId: String): Flow<User?>
    fun getAllUsers(): Flow<List<User>>
    suspend fun insertUser(user: User)
    suspend fun updateUser(user: User)
    suspend fun deleteUser(user: User)
    suspend fun updateUserXpAndLevel(userId: String, xp: Int, level: Int)
    suspend fun updateUserStreak(userId: String, streak: Int)
}

