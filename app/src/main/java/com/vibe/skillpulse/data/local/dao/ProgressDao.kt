package com.vibe.skillpulse.data.local.dao

import androidx.room.*
import com.vibe.skillpulse.data.local.entity.ProgressEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ProgressDao {
    @Query("SELECT * FROM progress WHERE userId = :userId")
    fun getProgressByUserId(userId: String): Flow<List<ProgressEntity>>
    
    @Query("SELECT * FROM progress WHERE userId = :userId AND courseId = :courseId")
    fun getProgressByUserAndCourse(userId: String, courseId: String): Flow<ProgressEntity?>
    
    @Query("SELECT * FROM progress WHERE userId = :userId AND isCompleted = 1")
    fun getCompletedProgressByUserId(userId: String): Flow<List<ProgressEntity>>
    
    @Query("SELECT COUNT(*) FROM progress WHERE userId = :userId AND isCompleted = 1")
    fun getCompletedCoursesCount(userId: String): Flow<Int>
    
    @Query("SELECT SUM(timeSpent) FROM progress WHERE userId = :userId")
    fun getTotalTimeSpent(userId: String): Flow<Int?>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProgress(progress: ProgressEntity)
    
    @Update
    suspend fun updateProgress(progress: ProgressEntity)
    
    @Delete
    suspend fun deleteProgress(progress: ProgressEntity)
    
    @Query("UPDATE progress SET progressPercentage = :percentage, timeSpent = :timeSpent, lastAccessedAt = :lastAccessed WHERE userId = :userId AND courseId = :courseId")
    suspend fun updateProgressPercentage(userId: String, courseId: String, percentage: Float, timeSpent: Int, lastAccessed: Long = System.currentTimeMillis())
    
    @Query("UPDATE progress SET isCompleted = 1, completedAt = :completedAt WHERE userId = :userId AND courseId = :courseId")
    suspend fun markCourseCompleted(userId: String, courseId: String, completedAt: Long = System.currentTimeMillis())
}

