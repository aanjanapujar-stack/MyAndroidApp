package com.manekelsa.di

import com.manekelsa.data.repository.FirebaseAuthRepository
import com.manekelsa.data.repository.FirebaseUserRepository
import com.manekelsa.data.repository.FirebaseWorkerRepository
import com.manekelsa.domain.repository.AuthRepository
import com.manekelsa.domain.repository.UserRepository
import com.manekelsa.domain.repository.WorkerRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindAuthRepository(repository: FirebaseAuthRepository): AuthRepository

    @Binds
    @Singleton
    abstract fun bindWorkerRepository(repository: FirebaseWorkerRepository): WorkerRepository

    @Binds
    @Singleton
    abstract fun bindUserRepository(repository: FirebaseUserRepository): UserRepository
}
