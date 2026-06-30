package com.superapp.ui.screens.quote;

import com.superapp.data.repository.QuoteRepository;
import com.superapp.util.LocationProvider;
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
public final class QuoteViewModel_Factory implements Factory<QuoteViewModel> {
  private final Provider<QuoteRepository> repoProvider;

  private final Provider<LocationProvider> locationProvider;

  public QuoteViewModel_Factory(Provider<QuoteRepository> repoProvider,
      Provider<LocationProvider> locationProvider) {
    this.repoProvider = repoProvider;
    this.locationProvider = locationProvider;
  }

  @Override
  public QuoteViewModel get() {
    return newInstance(repoProvider.get(), locationProvider.get());
  }

  public static QuoteViewModel_Factory create(Provider<QuoteRepository> repoProvider,
      Provider<LocationProvider> locationProvider) {
    return new QuoteViewModel_Factory(repoProvider, locationProvider);
  }

  public static QuoteViewModel newInstance(QuoteRepository repo, LocationProvider location) {
    return new QuoteViewModel(repo, location);
  }
}
