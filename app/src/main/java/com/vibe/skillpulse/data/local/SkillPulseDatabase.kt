package com.vibe.skillpulse.data.local

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import android.content.Context
import com.vibe.skillpulse.data.local.dao.*
import com.vibe.skillpulse.data.local.entity.*

@Database(
    entities = [
        UserEntity::class,
        CourseEntity::class,
        BadgeEntity::class,
        ProgressEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class SkillPulseDatabase : RoomDatabase() {
    
    abstract fun userDao(): UserDao
    abstract fun courseDao(): CourseDao
    abstract fun badgeDao(): BadgeDao
    abstract fun progressDao(): ProgressDao
    
    companion object {
        @Volatile
        private var INSTANCE: SkillPulseDatabase? = null
        
        fun getDatabase(context: Context): SkillPulseDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    SkillPulseDatabase::class.java,
                    "skillpulse_database"
                )
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}

