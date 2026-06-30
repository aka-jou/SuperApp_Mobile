package com.superapp.ui.screens.splash;

import com.superapp.data.repository.AuthRepository;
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
public final class SplashViewModel_Factory implements Factory<SplashViewModel> {
  private final Provider<AuthRepository> authProvider;

  public SplashViewModel_Factory(Provider<AuthRepository> authProvider) {
    this.authProvider = authProvider;
  }

  @Override
  public SplashViewModel get() {
    return newInstance(authProvider.get());
  }

  public static SplashViewModel_Factory create(Provider<AuthRepository> authProvider) {
    return new SplashViewModel_Factory(authProvider);
  }

  public static SplashViewModel newInstance(AuthRepository auth) {
    return new SplashViewModel(auth);
  }
}
