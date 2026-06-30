package com.superapp.ui.screens.list;

import com.superapp.data.repository.ListRepository;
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
public final class ListsViewModel_Factory implements Factory<ListsViewModel> {
  private final Provider<ListRepository> repoProvider;

  public ListsViewModel_Factory(Provider<ListRepository> repoProvider) {
    this.repoProvider = repoProvider;
  }

  @Override
  public ListsViewModel get() {
    return newInstance(repoProvider.get());
  }

  public static ListsViewModel_Factory create(Provider<ListRepository> repoProvider) {
    return new ListsViewModel_Factory(repoProvider);
  }

  public static ListsViewModel newInstance(ListRepository repo) {
    return new ListsViewModel(repo);
  }
}
