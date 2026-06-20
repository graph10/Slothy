package com.slothy.data.repository;

import com.slothy.core.database.dao.ActivityDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class ActivityRepositoryImpl_Factory implements Factory<ActivityRepositoryImpl> {
  private final Provider<ActivityDao> activityDaoProvider;

  public ActivityRepositoryImpl_Factory(Provider<ActivityDao> activityDaoProvider) {
    this.activityDaoProvider = activityDaoProvider;
  }

  @Override
  public ActivityRepositoryImpl get() {
    return newInstance(activityDaoProvider.get());
  }

  public static ActivityRepositoryImpl_Factory create(Provider<ActivityDao> activityDaoProvider) {
    return new ActivityRepositoryImpl_Factory(activityDaoProvider);
  }

  public static ActivityRepositoryImpl newInstance(ActivityDao activityDao) {
    return new ActivityRepositoryImpl(activityDao);
  }
}
