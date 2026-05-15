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

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0006J\u000e\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u0010R\u001a\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0012"}, d2 = {"Lcom/manekelsa/viewmodel/LocalWorkerStore;", "", "()V", "_workers", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/manekelsa/model/Worker;", "workers", "Lkotlinx/coroutines/flow/StateFlow;", "getWorkers", "()Lkotlinx/coroutines/flow/StateFlow;", "add", "", "worker", "delete", "workerId", "", "find", "app_debug"})
public final class LocalWorkerStore {
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<com.manekelsa.model.Worker>> _workers = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.StateFlow<java.util.List<com.manekelsa.model.Worker>> workers = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.manekelsa.viewmodel.LocalWorkerStore INSTANCE = null;
    
    private LocalWorkerStore() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.manekelsa.model.Worker>> getWorkers() {
        return null;
    }
    
    public final void add(@org.jetbrains.annotations.NotNull()
    com.manekelsa.model.Worker worker) {
    }
    
    public final void delete(@org.jetbrains.annotations.NotNull()
    java.lang.String workerId) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.manekelsa.model.Worker find(@org.jetbrains.annotations.NotNull()
    java.lang.String workerId) {
        return null;
    }
}