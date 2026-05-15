package com.manekelsa.di;

import com.manekelsa.data.repository.FirebaseAuthRepository;
import com.manekelsa.data.repository.FirebaseUserRepository;
import com.manekelsa.data.repository.FirebaseWorkerRepository;
import com.manekelsa.domain.repository.AuthRepository;
import com.manekelsa.domain.repository.UserRepository;
import com.manekelsa.domain.repository.WorkerRepository;
import dagger.Binds;
import dagger.Module;
import dagger.hilt.InstallIn;
import dagger.hilt.components.SingletonComponent;
import javax.inject.Singleton;

@dagger.Module()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\'\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\'J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\tH\'J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\fH\'\u00a8\u0006\r"}, d2 = {"Lcom/manekelsa/di/RepositoryModule;", "", "()V", "bindAuthRepository", "Lcom/manekelsa/domain/repository/AuthRepository;", "repository", "Lcom/manekelsa/data/repository/FirebaseAuthRepository;", "bindUserRepository", "Lcom/manekelsa/domain/repository/UserRepository;", "Lcom/manekelsa/data/repository/FirebaseUserRepository;", "bindWorkerRepository", "Lcom/manekelsa/domain/repository/WorkerRepository;", "Lcom/manekelsa/data/repository/FirebaseWorkerRepository;", "app_debug"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public abstract class RepositoryModule {
    
    public RepositoryModule() {
        super();
    }
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.manekelsa.domain.repository.AuthRepository bindAuthRepository(@org.jetbrains.annotations.NotNull()
    com.manekelsa.data.repository.FirebaseAuthRepository repository);
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.manekelsa.domain.repository.WorkerRepository bindWorkerRepository(@org.jetbrains.annotations.NotNull()
    com.manekelsa.data.repository.FirebaseWorkerRepository repository);
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.manekelsa.domain.repository.UserRepository bindUserRepository(@org.jetbrains.annotations.NotNull()
    com.manekelsa.data.repository.FirebaseUserRepository repository);
}