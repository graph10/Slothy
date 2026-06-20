package com.slothy.presentation.screens.goals;

import com.slothy.domain.repository.ActivityRepository;
import com.slothy.domain.repository.GoalRepository;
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
public final class GoalsViewModel_Factory implements Factory<GoalsViewModel> {
  private final Provider<ActivityRepository> activityRepositoryProvider;

  private final Provider<GoalRepository> goalRepositoryProvider;

  public GoalsViewModel_Factory(Provider<ActivityRepository> activityRepositoryProvider,
      Provider<GoalRepository> goalRepositoryProvider) {
    this.activityRepositoryProvider = activityRepositoryProvider;
    this.goalRepositoryProvider = goalRepositoryProvider;
  }

  @Override
  public GoalsViewModel get() {
    return newInstance(activityRepositoryProvider.get(), goalRepositoryProvider.get());
  }

  public static GoalsViewModel_Factory create(
      Provider<ActivityRepository> activityRepositoryProvider,
      Provider<GoalRepository> goalRepositoryProvider) {
    return new GoalsViewModel_Factory(activityRepositoryProvider, goalRepositoryProvider);
  }

  public static GoalsViewModel newInstance(ActivityRepository activityRepository,
      GoalRepository goalRepository) {
    return new GoalsViewModel(activityRepository, goalRepository);
  }
}
