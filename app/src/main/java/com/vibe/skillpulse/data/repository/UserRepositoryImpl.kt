package com.vibe.skillpulse.data.repository

import com.vibe.skillpulse.data.local.dao.UserDao
import com.vibe.skillpulse.data.mapper.toUser
import com.vibe.skillpulse.data.mapper.toUserEntity
import com.vibe.skillpulse.domain.model.User
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val userDao: UserDao
) : UserRepository {
    
    override fun getUserById(userId: String): Flow<User?> {
        return userDao.getUserById(userId).map { it?.toUser() }
    }
    
    override fun getAllUsers(): Flow<List<User>> {
        return userDao.getAllUsers().map { entities ->
            entities.map { it.toUser() }
        }
    }
    
    override suspend fun insertUser(user: User) {
        userDao.insertUser(user.toUserEntity())
    }
    
    override suspend fun updateUser(user: User) {
        userDao.updateUser(user.toUserEntity())
    }
    
    override suspend fun deleteUser(user: User) {
        userDao.deleteUser(user.toUserEntity())
    }
    
    override suspend fun updateUserXpAndLevel(userId: String, xp: Int, level: Int) {
        userDao.updateUserXpAndLevel(userId, xp, level)
    }
    
    override suspend fun updateUserStreak(userId: String, streak: Int) {
        userDao.updateUserStreak(userId, streak)
    }
}

