package com.superapp.ui.screens.favorites;

import com.superapp.data.repository.HistoryRepository;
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
public final class FavoritesVM_Factory implements Factory<FavoritesVM> {
  private final Provider<HistoryRepository> repoProvider;

  public FavoritesVM_Factory(Provider<HistoryRepository> repoProvider) {
    this.repoProvider = repoProvider;
  }

  @Override
  public FavoritesVM get() {
    return newInstance(repoProvider.get());
  }

  public static FavoritesVM_Factory create(Provider<HistoryRepository> repoProvider) {
    return new FavoritesVM_Factory(repoProvider);
  }

  public static FavoritesVM newInstance(HistoryRepository repo) {
    return new FavoritesVM(repo);
  }
}
