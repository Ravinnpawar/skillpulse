package com.vibe.skillpulse.di

import com.vibe.skillpulse.data.repository.AuthRepository
import com.vibe.skillpulse.data.repository.AuthRepositoryImpl
import com.vibe.skillpulse.data.repository.UserRepository
import com.vibe.skillpulse.data.repository.UserRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    
    @Binds
    abstract fun bindUserRepository(
        userRepositoryImpl: UserRepositoryImpl
    ): UserRepository
    
    @Binds
    abstract fun bindAuthRepository(
        authRepositoryImpl: AuthRepositoryImpl
    ): AuthRepository
}
