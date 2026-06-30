package com.superapp.data.repository;

import com.superapp.data.api.SuperApi;
import com.superapp.data.local.datastore.AuthStore;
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
    "cast"
})
public final class AuthRepository_Factory implements Factory<AuthRepository> {
  private final Provider<SuperApi> apiProvider;

  private final Provider<AuthStore> storeProvider;

  public AuthRepository_Factory(Provider<SuperApi> apiProvider, Provider<AuthStore> storeProvider) {
    this.apiProvider = apiProvider;
    this.storeProvider = storeProvider;
  }

  @Override
  public AuthRepository get() {
    return newInstance(apiProvider.get(), storeProvider.get());
  }

  public static AuthRepository_Factory create(Provider<SuperApi> apiProvider,
      Provider<AuthStore> storeProvider) {
    return new AuthRepository_Factory(apiProvider, storeProvider);
  }

  public static AuthRepository newInstance(SuperApi api, AuthStore store) {
    return new AuthRepository(api, store);
  }
}
