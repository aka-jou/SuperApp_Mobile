package com.superapp.ui.screens.alerts;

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
public final class AlertsVM_Factory implements Factory<AlertsVM> {
  private final Provider<HistoryRepository> repoProvider;

  public AlertsVM_Factory(Provider<HistoryRepository> repoProvider) {
    this.repoProvider = repoProvider;
  }

  @Override
  public AlertsVM get() {
    return newInstance(repoProvider.get());
  }

  public static AlertsVM_Factory create(Provider<HistoryRepository> repoProvider) {
    return new AlertsVM_Factory(repoProvider);
  }

  public static AlertsVM newInstance(HistoryRepository repo) {
    return new AlertsVM(repo);
  }
}
