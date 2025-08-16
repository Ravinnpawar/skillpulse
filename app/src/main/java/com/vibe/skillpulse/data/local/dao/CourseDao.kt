package com.vibe.skillpulse.data.local.dao

import androidx.room.*
import com.vibe.skillpulse.data.local.entity.CourseEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CourseDao {
    @Query("SELECT * FROM courses")
    fun getAllCourses(): Flow<List<CourseEntity>>
    
    @Query("SELECT * FROM courses WHERE id = :courseId")
    fun getCourseById(courseId: String): Flow<CourseEntity?>
    
    @Query("SELECT * FROM courses WHERE isRecommended = 1 ORDER BY aiRelevanceScore DESC")
    fun getRecommendedCourses(): Flow<List<CourseEntity>>
    
    @Query("SELECT * FROM courses WHERE skillArea = :skillArea")
    fun getCoursesBySkillArea(skillArea: String): Flow<List<CourseEntity>>
    
    @Query("SELECT * FROM courses WHERE isCompleted = 1")
    fun getCompletedCourses(): Flow<List<CourseEntity>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCourse(course: CourseEntity)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCourses(courses: List<CourseEntity>)
    
    @Update
    suspend fun updateCourse(course: CourseEntity)
    
    @Delete
    suspend fun deleteCourse(course: CourseEntity)
    
    @Query("UPDATE courses SET isCompleted = :completed WHERE id = :courseId")
    suspend fun updateCourseCompletion(courseId: String, completed: Boolean)
}

