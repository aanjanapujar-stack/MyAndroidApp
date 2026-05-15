package com.manekelsa.viewmodel;

import com.manekelsa.domain.repository.WorkerRepository;
import com.manekelsa.util.NetworkMonitor;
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
public final class HomeViewModel_Factory implements Factory<HomeViewModel> {
  private final Provider<WorkerRepository> workerRepositoryProvider;

  private final Provider<NetworkMonitor> networkMonitorProvider;

  public HomeViewModel_Factory(Provider<WorkerRepository> workerRepositoryProvider,
      Provider<NetworkMonitor> networkMonitorProvider) {
    this.workerRepositoryProvider = workerRepositoryProvider;
    this.networkMonitorProvider = networkMonitorProvider;
  }

  @Override
  public HomeViewModel get() {
    return newInstance(workerRepositoryProvider.get(), networkMonitorProvider.get());
  }

  public static HomeViewModel_Factory create(Provider<WorkerRepository> workerRepositoryProvider,
      Provider<NetworkMonitor> networkMonitorProvider) {
    return new HomeViewModel_Factory(workerRepositoryProvider, networkMonitorProvider);
  }

  public static HomeViewModel newInstance(WorkerRepository workerRepository,
      NetworkMonitor networkMonitor) {
    return new HomeViewModel(workerRepository, networkMonitor);
  }
}
