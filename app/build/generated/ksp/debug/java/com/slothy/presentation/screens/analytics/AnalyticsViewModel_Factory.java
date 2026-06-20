package com.slothy.presentation.screens.analytics;

import com.slothy.domain.repository.ActivityRepository;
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
public final class AnalyticsViewModel_Factory implements Factory<AnalyticsViewModel> {
  private final Provider<ActivityRepository> activityRepositoryProvider;

  public AnalyticsViewModel_Factory(Provider<ActivityRepository> activityRepositoryProvider) {
    this.activityRepositoryProvider = activityRepositoryProvider;
  }

  @Override
  public AnalyticsViewModel get() {
    return newInstance(activityRepositoryProvider.get());
  }

  public static AnalyticsViewModel_Factory create(
      Provider<ActivityRepository> activityRepositoryProvider) {
    return new AnalyticsViewModel_Factory(activityRepositoryProvider);
  }

  public static AnalyticsViewModel newInstance(ActivityRepository activityRepository) {
    return new AnalyticsViewModel(activityRepository);
  }
}
