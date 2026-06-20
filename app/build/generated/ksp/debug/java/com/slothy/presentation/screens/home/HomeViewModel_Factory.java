package com.slothy.presentation.screens.home;

import com.slothy.core.datastore.PreferencesDataStore;
import com.slothy.domain.repository.ActivityRepository;
import com.slothy.domain.repository.GoalRepository;
import com.slothy.domain.repository.StepCounterRepository;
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
  private final Provider<ActivityRepository> activityRepositoryProvider;

  private final Provider<GoalRepository> goalRepositoryProvider;

  private final Provider<PreferencesDataStore> preferencesDataStoreProvider;

  private final Provider<StepCounterRepository> stepCounterRepositoryProvider;

  public HomeViewModel_Factory(Provider<ActivityRepository> activityRepositoryProvider,
      Provider<GoalRepository> goalRepositoryProvider,
      Provider<PreferencesDataStore> preferencesDataStoreProvider,
      Provider<StepCounterRepository> stepCounterRepositoryProvider) {
    this.activityRepositoryProvider = activityRepositoryProvider;
    this.goalRepositoryProvider = goalRepositoryProvider;
    this.preferencesDataStoreProvider = preferencesDataStoreProvider;
    this.stepCounterRepositoryProvider = stepCounterRepositoryProvider;
  }

  @Override
  public HomeViewModel get() {
    return newInstance(activityRepositoryProvider.get(), goalRepositoryProvider.get(), preferencesDataStoreProvider.get(), stepCounterRepositoryProvider.get());
  }

  public static HomeViewModel_Factory create(
      Provider<ActivityRepository> activityRepositoryProvider,
      Provider<GoalRepository> goalRepositoryProvider,
      Provider<PreferencesDataStore> preferencesDataStoreProvider,
      Provider<StepCounterRepository> stepCounterRepositoryProvider) {
    return new HomeViewModel_Factory(activityRepositoryProvider, goalRepositoryProvider, preferencesDataStoreProvider, stepCounterRepositoryProvider);
  }

  public static HomeViewModel newInstance(ActivityRepository activityRepository,
      GoalRepository goalRepository, PreferencesDataStore preferencesDataStore,
      StepCounterRepository stepCounterRepository) {
    return new HomeViewModel(activityRepository, goalRepository, preferencesDataStore, stepCounterRepository);
  }
}
