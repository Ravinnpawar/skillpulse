package com.vibe.skillpulse.di

import android.content.Context
import com.vibe.skillpulse.data.local.SkillPulseDatabase
import com.vibe.skillpulse.data.local.dao.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): SkillPulseDatabase {
        return SkillPulseDatabase.getDatabase(context)
    }
    
    @Provides
    fun provideUserDao(database: SkillPulseDatabase): UserDao {
        return database.userDao()
    }
    
    @Provides
    fun provideCourseDao(database: SkillPulseDatabase): CourseDao {
        return database.courseDao()
    }
    
    @Provides
    fun provideBadgeDao(database: SkillPulseDatabase): BadgeDao {
        return database.badgeDao()
    }
    
    @Provides
    fun provideProgressDao(database: SkillPulseDatabase): ProgressDao {
        return database.progressDao()
    }
}

