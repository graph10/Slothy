package com.slothy.di;

import android.content.Context;
import com.slothy.core.datastore.PreferencesDataStore;
import com.slothy.domain.repository.ActivityRepository;
import com.slothy.domain.repository.StepCounterRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class AppModule_ProvideStepCounterRepositoryFactory implements Factory<StepCounterRepository> {
  private final Provider<Context> contextProvider;

  private final Provider<PreferencesDataStore> preferencesDataStoreProvider;

  private final Provider<ActivityRepository> activityRepositoryProvider;

  public AppModule_ProvideStepCounterRepositoryFactory(Provider<Context> contextProvider,
      Provider<PreferencesDataStore> preferencesDataStoreProvider,
      Provider<ActivityRepository> activityRepositoryProvider) {
    this.contextProvider = contextProvider;
    this.preferencesDataStoreProvider = preferencesDataStoreProvider;
    this.activityRepositoryProvider = activityRepositoryProvider;
  }

  @Override
  public StepCounterRepository get() {
    return provideStepCounterRepository(contextProvider.get(), preferencesDataStoreProvider.get(), activityRepositoryProvider.get());
  }

  public static AppModule_ProvideStepCounterRepositoryFactory create(
      Provider<Context> contextProvider,
      Provider<PreferencesDataStore> preferencesDataStoreProvider,
      Provider<ActivityRepository> activityRepositoryProvider) {
    return new AppModule_ProvideStepCounterRepositoryFactory(contextProvider, preferencesDataStoreProvider, activityRepositoryProvider);
  }

  public static StepCounterRepository provideStepCounterRepository(Context context,
      PreferencesDataStore preferencesDataStore, ActivityRepository activityRepository) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideStepCounterRepository(context, preferencesDataStore, activityRepository));
  }
}
