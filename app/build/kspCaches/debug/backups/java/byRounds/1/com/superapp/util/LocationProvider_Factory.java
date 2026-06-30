package com.superapp.util;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class LocationProvider_Factory implements Factory<LocationProvider> {
  private final Provider<Context> ctxProvider;

  public LocationProvider_Factory(Provider<Context> ctxProvider) {
    this.ctxProvider = ctxProvider;
  }

  @Override
  public LocationProvider get() {
    return newInstance(ctxProvider.get());
  }

  public static LocationProvider_Factory create(Provider<Context> ctxProvider) {
    return new LocationProvider_Factory(ctxProvider);
  }

  public static LocationProvider newInstance(Context ctx) {
    return new LocationProvider(ctx);
  }
}
