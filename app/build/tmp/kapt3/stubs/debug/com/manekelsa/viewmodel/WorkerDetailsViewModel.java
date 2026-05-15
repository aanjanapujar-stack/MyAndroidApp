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

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0014R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2 = {"Lcom/manekelsa/viewmodel/WorkerDetailsViewModel;", "Landroidx/lifecycle/ViewModel;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "workerRepository", "Lcom/manekelsa/domain/repository/WorkerRepository;", "(Landroidx/lifecycle/SavedStateHandle;Lcom/manekelsa/domain/repository/WorkerRepository;)V", "message", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/manekelsa/viewmodel/WorkerDetailsUiState;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "workerId", "deleteWorker", "", "rate", "score", "", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class WorkerDetailsViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.manekelsa.domain.repository.WorkerRepository workerRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String workerId = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> message = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.manekelsa.viewmodel.WorkerDetailsUiState> uiState = null;
    
    @javax.inject.Inject()
    public WorkerDetailsViewModel(@org.jetbrains.annotations.NotNull()
    androidx.lifecycle.SavedStateHandle savedStateHandle, @org.jetbrains.annotations.NotNull()
    com.manekelsa.domain.repository.WorkerRepository workerRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.manekelsa.viewmodel.WorkerDetailsUiState> getUiState() {
        return null;
    }
    
    public final void rate(int score) {
    }
    
    public final void deleteWorker() {
    }
}