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
public final class HistoryRepository_Factory implements Factory<HistoryRepository> {
  private final Provider<SuperApi> apiProvider;

  public HistoryRepository_Factory(Provider<SuperApi> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public HistoryRepository get() {
    return newInstance(apiProvider.get());
  }

  public static HistoryRepository_Factory create(Provider<SuperApi> apiProvider) {
    return new HistoryRepository_Factory(apiProvider);
  }

  public static HistoryRepository newInstance(SuperApi api) {
    return new HistoryRepository(api);
  }
}
