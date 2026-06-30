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
public final class QuoteRepository_Factory implements Factory<QuoteRepository> {
  private final Provider<SuperApi> apiProvider;

  public QuoteRepository_Factory(Provider<SuperApi> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public QuoteRepository get() {
    return newInstance(apiProvider.get());
  }

  public static QuoteRepository_Factory create(Provider<SuperApi> apiProvider) {
    return new QuoteRepository_Factory(apiProvider);
  }

  public static QuoteRepository newInstance(SuperApi api) {
    return new QuoteRepository(api);
  }
}
