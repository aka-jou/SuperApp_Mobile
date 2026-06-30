package com.superapp.data.repository;

import com.superapp.data.api.SuperApi;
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
public final class ListRepository_Factory implements Factory<ListRepository> {
  private final Provider<SuperApi> apiProvider;

  public ListRepository_Factory(Provider<SuperApi> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public ListRepository get() {
    return newInstance(apiProvider.get());
  }

  public static ListRepository_Factory create(Provider<SuperApi> apiProvider) {
    return new ListRepository_Factory(apiProvider);
  }

  public static ListRepository newInstance(SuperApi api) {
    return new ListRepository(api);
  }
}
