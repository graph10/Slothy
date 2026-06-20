package com.slothy.di;

import com.slothy.core.database.AppDatabase;
import com.slothy.core.database.dao.ActivityDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class DatabaseModule_ProvideActivityDaoFactory implements Factory<ActivityDao> {
  private final Provider<AppDatabase> databaseProvider;

  public DatabaseModule_ProvideActivityDaoFactory(Provider<AppDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public ActivityDao get() {
    return provideActivityDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideActivityDaoFactory create(
      Provider<AppDatabase> databaseProvider) {
    return new DatabaseModule_ProvideActivityDaoFactory(databaseProvider);
  }

  public static ActivityDao provideActivityDao(AppDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideActivityDao(database));
  }
}
