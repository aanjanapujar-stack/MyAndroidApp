package com.manekelsa.viewmodel;

import androidx.lifecycle.SavedStateHandle;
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
public final class WorkerDetailsViewModel_Factory implements Factory<WorkerDetailsViewModel> {
  private final Provider<SavedStateHandle> savedStateHandleProvider;

  private final Provider<WorkerRepository> workerRepositoryProvider;

  public WorkerDetailsViewModel_Factory(Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<WorkerRepository> workerRepositoryProvider) {
    this.savedStateHandleProvider = savedStateHandleProvider;
    this.workerRepositoryProvider = workerRepositoryProvider;
  }

  @Override
  public WorkerDetailsViewModel get() {
    return newInstance(savedStateHandleProvider.get(), workerRepositoryProvider.get());
  }

  public static WorkerDetailsViewModel_Factory create(
      Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<WorkerRepository> workerRepositoryProvider) {
    return new WorkerDetailsViewModel_Factory(savedStateHandleProvider, workerRepositoryProvider);
  }

  public static WorkerDetailsViewModel newInstance(SavedStateHandle savedStateHandle,
      WorkerRepository workerRepository) {
    return new WorkerDetailsViewModel(savedStateHandle, workerRepository);
  }
}
