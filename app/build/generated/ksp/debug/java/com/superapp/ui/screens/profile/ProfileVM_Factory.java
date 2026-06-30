package com.superapp.ui.screens.profile;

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
public final class ProfileVM_Factory implements Factory<ProfileVM> {
  private final Provider<AuthRepository> authProvider;

  public ProfileVM_Factory(Provider<AuthRepository> authProvider) {
    this.authProvider = authProvider;
  }

  @Override
  public ProfileVM get() {
    return newInstance(authProvider.get());
  }

  public static ProfileVM_Factory create(Provider<AuthRepository> authProvider) {
    return new ProfileVM_Factory(authProvider);
  }

  public static ProfileVM newInstance(AuthRepository auth) {
    return new ProfileVM(auth);
  }
}
