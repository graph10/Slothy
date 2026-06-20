package com.slothy.data.repository;

import android.content.Context;
import com.slothy.core.datastore.PreferencesDataStore;
import com.slothy.domain.repository.ActivityRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class StepCounterRepositoryImpl_Factory implements Factory<StepCounterRepositoryImpl> {
  private final Provider<Context> contextProvider;

  private final Provider<PreferencesDataStore> preferencesDataStoreProvider;

  private final Provider<ActivityRepository> activityRepositoryProvider;

  public StepCounterRepositoryImpl_Factory(Provider<Context> contextProvider,
      Provider<PreferencesDataStore> preferencesDataStoreProvider,
      Provider<ActivityRepository> activityRepositoryProvider) {
    this.contextProvider = contextProvider;
    this.preferencesDataStoreProvider = preferencesDataStoreProvider;
    this.activityRepositoryProvider = activityRepositoryProvider;
  }

  @Override
  public StepCounterRepositoryImpl get() {
    return newInstance(contextProvider.get(), preferencesDataStoreProvider.get(), activityRepositoryProvider.get());
  }

  public static StepCounterRepositoryImpl_Factory create(Provider<Context> contextProvider,
      Provider<PreferencesDataStore> preferencesDataStoreProvider,
      Provider<ActivityRepository> activityRepositoryProvider) {
    return new StepCounterRepositoryImpl_Factory(contextProvider, preferencesDataStoreProvider, activityRepositoryProvider);
  }

  public static StepCounterRepositoryImpl newInstance(Context context,
      PreferencesDataStore preferencesDataStore, ActivityRepository activityRepository) {
    return new StepCounterRepositoryImpl(context, preferencesDataStore, activityRepository);
  }
}
