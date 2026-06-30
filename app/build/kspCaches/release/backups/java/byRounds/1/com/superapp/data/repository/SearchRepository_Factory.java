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
public final class SearchRepository_Factory implements Factory<SearchRepository> {
  private final Provider<SuperApi> apiProvider;

  public SearchRepository_Factory(Provider<SuperApi> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public SearchRepository get() {
    return newInstance(apiProvider.get());
  }

  public static SearchRepository_Factory create(Provider<SuperApi> apiProvider) {
    return new SearchRepository_Factory(apiProvider);
  }

  public static SearchRepository newInstance(SuperApi api) {
    return new SearchRepository(api);
  }
}
