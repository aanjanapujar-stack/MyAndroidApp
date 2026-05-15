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

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0006\u0010\u0016\u001a\u00020\u0017J\u001f\u0010\u0018\u001a\u00020\u00172\u0017\u0010\u0019\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u001a\u00a2\u0006\u0002\b\u001bR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c"}, d2 = {"Lcom/manekelsa/viewmodel/WorkerFormViewModel;", "Landroidx/lifecycle/ViewModel;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "authRepository", "Lcom/manekelsa/domain/repository/AuthRepository;", "userRepository", "Lcom/manekelsa/domain/repository/UserRepository;", "workerRepository", "Lcom/manekelsa/domain/repository/WorkerRepository;", "(Landroidx/lifecycle/SavedStateHandle;Lcom/manekelsa/domain/repository/AuthRepository;Lcom/manekelsa/domain/repository/UserRepository;Lcom/manekelsa/domain/repository/WorkerRepository;)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/manekelsa/viewmodel/WorkerFormState;", "editingWorker", "Lcom/manekelsa/model/Worker;", "editingWorkerId", "", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "save", "", "update", "reducer", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class WorkerFormViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.manekelsa.domain.repository.AuthRepository authRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.manekelsa.domain.repository.UserRepository userRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.manekelsa.domain.repository.WorkerRepository workerRepository = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String editingWorkerId = null;
    @org.jetbrains.annotations.Nullable()
    private final com.manekelsa.model.Worker editingWorker = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.manekelsa.viewmodel.WorkerFormState> _state = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.manekelsa.viewmodel.WorkerFormState> state = null;
    
    @javax.inject.Inject()
    public WorkerFormViewModel(@org.jetbrains.annotations.NotNull()
    androidx.lifecycle.SavedStateHandle savedStateHandle, @org.jetbrains.annotations.NotNull()
    com.manekelsa.domain.repository.AuthRepository authRepository, @org.jetbrains.annotations.NotNull()
    com.manekelsa.domain.repository.UserRepository userRepository, @org.jetbrains.annotations.NotNull()
    com.manekelsa.domain.repository.WorkerRepository workerRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.manekelsa.viewmodel.WorkerFormState> getState() {
        return null;
    }
    
    public final void update(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super com.manekelsa.viewmodel.WorkerFormState, com.manekelsa.viewmodel.WorkerFormState> reducer) {
    }
    
    public final void save() {
    }
}