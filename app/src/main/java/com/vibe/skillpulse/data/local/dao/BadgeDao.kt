package com.vibe.skillpulse.data.local.dao

import androidx.room.*
import com.vibe.skillpulse.data.local.entity.BadgeEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface BadgeDao {
    @Query("SELECT * FROM badges")
    fun getAllBadges(): Flow<List<BadgeEntity>>
    
    @Query("SELECT * FROM badges WHERE id = :badgeId")
    fun getBadgeById(badgeId: String): Flow<BadgeEntity?>
    
    @Query("SELECT * FROM badges WHERE isUnlocked = 1")
    fun getUnlockedBadges(): Flow<List<BadgeEntity>>
    
    @Query("SELECT * FROM badges WHERE isUnlocked = 0")
    fun getLockedBadges(): Flow<List<BadgeEntity>>
    
    @Query("SELECT * FROM badges WHERE category = :category")
    fun getBadgesByCategory(category: String): Flow<List<BadgeEntity>>
    
    @Query("SELECT * FROM badges WHERE rarity = :rarity")
    fun getBadgesByRarity(rarity: String): Flow<List<BadgeEntity>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBadge(badge: BadgeEntity)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBadges(badges: List<BadgeEntity>)
    
    @Update
    suspend fun updateBadge(badge: BadgeEntity)
    
    @Delete
    suspend fun deleteBadge(badge: BadgeEntity)
    
    @Query("UPDATE badges SET isUnlocked = 1, unlockedAt = :unlockedAt WHERE id = :badgeId")
    suspend fun unlockBadge(badgeId: String, unlockedAt: Long = System.currentTimeMillis())
}

