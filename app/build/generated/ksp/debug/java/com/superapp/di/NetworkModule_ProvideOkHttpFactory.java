package com.superapp.di;

import com.superapp.data.local.datastore.AuthStore;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import okhttp3.OkHttpClient;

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
public final class NetworkModule_ProvideOkHttpFactory implements Factory<OkHttpClient> {
  private final Provider<AuthStore> authStoreProvider;

  public NetworkModule_ProvideOkHttpFactory(Provider<AuthStore> authStoreProvider) {
    this.authStoreProvider = authStoreProvider;
  }

  @Override
  public OkHttpClient get() {
    return provideOkHttp(authStoreProvider.get());
  }

  public static NetworkModule_ProvideOkHttpFactory create(Provider<AuthStore> authStoreProvider) {
    return new NetworkModule_ProvideOkHttpFactory(authStoreProvider);
  }

  public static OkHttpClient provideOkHttp(AuthStore authStore) {
    return Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideOkHttp(authStore));
  }
}
