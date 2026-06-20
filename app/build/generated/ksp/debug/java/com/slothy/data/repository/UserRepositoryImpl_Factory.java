package com.slothy.data.repository;

import com.slothy.core.database.dao.UserDao;
import com.slothy.core.network.ApiService;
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
public final class UserRepositoryImpl_Factory implements Factory<UserRepositoryImpl> {
  private final Provider<ApiService> apiServiceProvider;

  private final Provider<UserDao> userDaoProvider;

  public UserRepositoryImpl_Factory(Provider<ApiService> apiServiceProvider,
      Provider<UserDao> userDaoProvider) {
    this.apiServiceProvider = apiServiceProvider;
    this.userDaoProvider = userDaoProvider;
  }

  @Override
  public UserRepositoryImpl get() {
    return newInstance(apiServiceProvider.get(), userDaoProvider.get());
  }

  public static UserRepositoryImpl_Factory create(Provider<ApiService> apiServiceProvider,
      Provider<UserDao> userDaoProvider) {
    return new UserRepositoryImpl_Factory(apiServiceProvider, userDaoProvider);
  }

  public static UserRepositoryImpl newInstance(ApiService apiService, UserDao userDao) {
    return new UserRepositoryImpl(apiService, userDao);
  }
}
