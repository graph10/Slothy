package com.slothy.presentation.screens.settings;

import com.slothy.core.datastore.PreferencesDataStore;
import com.slothy.domain.repository.ActivityRepository;
import com.slothy.domain.repository.GoalRepository;
import com.slothy.domain.repository.UserRepository;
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
public final class SettingsViewModel_Factory implements Factory<SettingsViewModel> {
  private final Provider<ActivityRepository> activityRepositoryProvider;

  private final Provider<GoalRepository> goalRepositoryProvider;

  private final Provider<UserRepository> userRepositoryProvider;

  private final Provider<PreferencesDataStore> preferencesDataStoreProvider;

  public SettingsViewModel_Factory(Provider<ActivityRepository> activityRepositoryProvider,
      Provider<GoalRepository> goalRepositoryProvider,
      Provider<UserRepository> userRepositoryProvider,
      Provider<PreferencesDataStore> preferencesDataStoreProvider) {
    this.activityRepositoryProvider = activityRepositoryProvider;
    this.goalRepositoryProvider = goalRepositoryProvider;
    this.userRepositoryProvider = userRepositoryProvider;
    this.preferencesDataStoreProvider = preferencesDataStoreProvider;
  }

  @Override
  public SettingsViewModel get() {
    return newInstance(activityRepositoryProvider.get(), goalRepositoryProvider.get(), userRepositoryProvider.get(), preferencesDataStoreProvider.get());
  }

  public static SettingsViewModel_Factory create(
      Provider<ActivityRepository> activityRepositoryProvider,
      Provider<GoalRepository> goalRepositoryProvider,
      Provider<UserRepository> userRepositoryProvider,
      Provider<PreferencesDataStore> preferencesDataStoreProvider) {
    return new SettingsViewModel_Factory(activityRepositoryProvider, goalRepositoryProvider, userRepositoryProvider, preferencesDataStoreProvider);
  }

  public static SettingsViewModel newInstance(ActivityRepository activityRepository,
      GoalRepository goalRepository, UserRepository userRepository,
      PreferencesDataStore preferencesDataStore) {
    return new SettingsViewModel(activityRepository, goalRepository, userRepository, preferencesDataStore);
  }
}
