package com.superapp.ui.screens.history;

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
public final class HistoryVM_Factory implements Factory<HistoryVM> {
  private final Provider<HistoryRepository> repoProvider;

  public HistoryVM_Factory(Provider<HistoryRepository> repoProvider) {
    this.repoProvider = repoProvider;
  }

  @Override
  public HistoryVM get() {
    return newInstance(repoProvider.get());
  }

  public static HistoryVM_Factory create(Provider<HistoryRepository> repoProvider) {
    return new HistoryVM_Factory(repoProvider);
  }

  public static HistoryVM newInstance(HistoryRepository repo) {
    return new HistoryVM(repo);
  }
}
