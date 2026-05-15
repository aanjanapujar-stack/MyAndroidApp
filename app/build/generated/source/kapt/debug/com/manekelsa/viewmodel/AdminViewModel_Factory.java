package com.manekelsa.viewmodel;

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
public final class AdminViewModel_Factory implements Factory<AdminViewModel> {
  private final Provider<WorkerRepository> workerRepositoryProvider;

  public AdminViewModel_Factory(Provider<WorkerRepository> workerRepositoryProvider) {
    this.workerRepositoryProvider = workerRepositoryProvider;
  }

  @Override
  public AdminViewModel get() {
    return newInstance(workerRepositoryProvider.get());
  }

  public static AdminViewModel_Factory create(Provider<WorkerRepository> workerRepositoryProvider) {
    return new AdminViewModel_Factory(workerRepositoryProvider);
  }

  public static AdminViewModel newInstance(WorkerRepository workerRepository) {
    return new AdminViewModel(workerRepository);
  }
}
