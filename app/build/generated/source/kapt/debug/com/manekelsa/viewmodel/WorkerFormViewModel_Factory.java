package com.manekelsa.viewmodel;

import androidx.lifecycle.SavedStateHandle;
import com.manekelsa.domain.repository.AuthRepository;
import com.manekelsa.domain.repository.UserRepository;
import com.manekelsa.domain.repository.WorkerRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class WorkerFormViewModel_Factory implements Factory<WorkerFormViewModel> {
  private final Provider<SavedStateHandle> savedStateHandleProvider;

  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<UserRepository> userRepositoryProvider;

  private final Provider<WorkerRepository> workerRepositoryProvider;

  public WorkerFormViewModel_Factory(Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<AuthRepository> authRepositoryProvider,
      Provider<UserRepository> userRepositoryProvider,
      Provider<WorkerRepository> workerRepositoryProvider) {
    this.savedStateHandleProvider = savedStateHandleProvider;
    this.authRepositoryProvider = authRepositoryProvider;
    this.userRepositoryProvider = userRepositoryProvider;
    this.workerRepositoryProvider = workerRepositoryProvider;
  }

  @Override
  public WorkerFormViewModel get() {
    return newInstance(savedStateHandleProvider.get(), authRepositoryProvider.get(), userRepositoryProvider.get(), workerRepositoryProvider.get());
  }

  public static WorkerFormViewModel_Factory create(
      Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<AuthRepository> authRepositoryProvider,
      Provider<UserRepository> userRepositoryProvider,
      Provider<WorkerRepository> workerRepositoryProvider) {
    return new WorkerFormViewModel_Factory(savedStateHandleProvider, authRepositoryProvider, userRepositoryProvider, workerRepositoryProvider);
  }

  public static WorkerFormViewModel newInstance(SavedStateHandle savedStateHandle,
      AuthRepository authRepository, UserRepository userRepository,
      WorkerRepository workerRepository) {
    return new WorkerFormViewModel(savedStateHandle, authRepository, userRepository, workerRepository);
  }
}
