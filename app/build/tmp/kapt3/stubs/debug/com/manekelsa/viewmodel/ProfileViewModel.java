package com.manekelsa.viewmodel;

import android.app.Activity;
import android.net.Uri;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.manekelsa.domain.repository.AuthRepository;
import com.manekelsa.domain.repository.UserRepository;
import com.manekelsa.domain.repository.WorkerRepository;
import com.manekelsa.model.Rating;
import com.manekelsa.model.SkillCategory;
import com.manekelsa.model.UiState;
import com.manekelsa.model.UserProfile;
import com.manekelsa.model.UserRole;
import com.manekelsa.model.Worker;
import com.manekelsa.util.NetworkMonitor;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2 = {"Lcom/manekelsa/viewmodel/ProfileViewModel;", "Landroidx/lifecycle/ViewModel;", "authRepository", "Lcom/manekelsa/domain/repository/AuthRepository;", "userRepository", "Lcom/manekelsa/domain/repository/UserRepository;", "workerRepository", "Lcom/manekelsa/domain/repository/WorkerRepository;", "(Lcom/manekelsa/domain/repository/AuthRepository;Lcom/manekelsa/domain/repository/UserRepository;Lcom/manekelsa/domain/repository/WorkerRepository;)V", "profile", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/manekelsa/model/UserProfile;", "getProfile", "()Lkotlinx/coroutines/flow/StateFlow;", "logout", "", "seedCategories", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class ProfileViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.manekelsa.domain.repository.AuthRepository authRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.manekelsa.domain.repository.WorkerRepository workerRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.manekelsa.model.UserProfile> profile = null;
    
    @javax.inject.Inject()
    public ProfileViewModel(@org.jetbrains.annotations.NotNull()
    com.manekelsa.domain.repository.AuthRepository authRepository, @org.jetbrains.annotations.NotNull()
    com.manekelsa.domain.repository.UserRepository userRepository, @org.jetbrains.annotations.NotNull()
    com.manekelsa.domain.repository.WorkerRepository workerRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.manekelsa.model.UserProfile> getProfile() {
        return null;
    }
    
    public final void logout() {
    }
    
    public final void seedCategories() {
    }
}