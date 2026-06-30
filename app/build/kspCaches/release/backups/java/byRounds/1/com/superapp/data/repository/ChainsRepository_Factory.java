package com.superapp.data.repository;

import com.superapp.data.api.SuperApi;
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
    "cast"
})
public final class ChainsRepository_Factory implements Factory<ChainsRepository> {
  private final Provider<SuperApi> apiProvider;

  public ChainsRepository_Factory(Provider<SuperApi> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public ChainsRepository get() {
    return newInstance(apiProvider.get());
  }

  public static ChainsRepository_Factory create(Provider<SuperApi> apiProvider) {
    return new ChainsRepository_Factory(apiProvider);
  }

  public static ChainsRepository newInstance(SuperApi api) {
    return new ChainsRepository(api);
  }
}
