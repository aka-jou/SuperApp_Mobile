package com.superapp.data.local.datastore;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class AuthStore_Factory implements Factory<AuthStore> {
  private final Provider<Context> ctxProvider;

  public AuthStore_Factory(Provider<Context> ctxProvider) {
    this.ctxProvider = ctxProvider;
  }

  @Override
  public AuthStore get() {
    return newInstance(ctxProvider.get());
  }

  public static AuthStore_Factory create(Provider<Context> ctxProvider) {
    return new AuthStore_Factory(ctxProvider);
  }

  public static AuthStore newInstance(Context ctx) {
    return new AuthStore(ctx);
  }
}
