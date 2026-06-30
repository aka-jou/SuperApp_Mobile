package com.superapp.ui.screens.home;

import com.superapp.data.repository.ChainsRepository;
import com.superapp.data.repository.ListRepository;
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
public final class HomeViewModel_Factory implements Factory<HomeViewModel> {
  private final Provider<ListRepository> listsProvider;

  private final Provider<ChainsRepository> chainsProvider;

  private final Provider<LocationProvider> locationProvider;

  public HomeViewModel_Factory(Provider<ListRepository> listsProvider,
      Provider<ChainsRepository> chainsProvider, Provider<LocationProvider> locationProvider) {
    this.listsProvider = listsProvider;
    this.chainsProvider = chainsProvider;
    this.locationProvider = locationProvider;
  }

  @Override
  public HomeViewModel get() {
    return newInstance(listsProvider.get(), chainsProvider.get(), locationProvider.get());
  }

  public static HomeViewModel_Factory create(Provider<ListRepository> listsProvider,
      Provider<ChainsRepository> chainsProvider, Provider<LocationProvider> locationProvider) {
    return new HomeViewModel_Factory(listsProvider, chainsProvider, locationProvider);
  }

  public static HomeViewModel newInstance(ListRepository lists, ChainsRepository chains,
      LocationProvider location) {
    return new HomeViewModel(lists, chains, location);
  }
}
