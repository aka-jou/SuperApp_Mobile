package com.superapp.ui.screens.search;

import com.superapp.data.repository.SearchRepository;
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
public final class SearchViewModel_Factory implements Factory<SearchViewModel> {
  private final Provider<SearchRepository> repoProvider;

  public SearchViewModel_Factory(Provider<SearchRepository> repoProvider) {
    this.repoProvider = repoProvider;
  }

  @Override
  public SearchViewModel get() {
    return newInstance(repoProvider.get());
  }

  public static SearchViewModel_Factory create(Provider<SearchRepository> repoProvider) {
    return new SearchViewModel_Factory(repoProvider);
  }

  public static SearchViewModel newInstance(SearchRepository repo) {
    return new SearchViewModel(repo);
  }
}
