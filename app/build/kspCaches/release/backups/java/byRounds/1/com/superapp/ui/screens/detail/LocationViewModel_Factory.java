package com.superapp.ui.screens.detail;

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
public final class LocationViewModel_Factory implements Factory<LocationViewModel> {
  private final Provider<LocationProvider> locationProvider;

  public LocationViewModel_Factory(Provider<LocationProvider> locationProvider) {
    this.locationProvider = locationProvider;
  }

  @Override
  public LocationViewModel get() {
    return newInstance(locationProvider.get());
  }

  public static LocationViewModel_Factory create(Provider<LocationProvider> locationProvider) {
    return new LocationViewModel_Factory(locationProvider);
  }

  public static LocationViewModel newInstance(LocationProvider location) {
    return new LocationViewModel(location);
  }
}
