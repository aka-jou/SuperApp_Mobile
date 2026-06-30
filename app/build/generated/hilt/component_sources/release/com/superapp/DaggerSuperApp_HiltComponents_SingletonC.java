package com.superapp;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.superapp.data.api.SuperApi;
import com.superapp.data.local.datastore.AuthStore;
import com.superapp.data.repository.AuthRepository;
import com.superapp.data.repository.ChainsRepository;
import com.superapp.data.repository.HistoryRepository;
import com.superapp.data.repository.ListRepository;
import com.superapp.data.repository.QuoteRepository;
import com.superapp.data.repository.SearchRepository;
import com.superapp.di.NetworkModule_ProvideApiFactory;
import com.superapp.di.NetworkModule_ProvideJsonFactory;
import com.superapp.di.NetworkModule_ProvideOkHttpFactory;
import com.superapp.di.NetworkModule_ProvideRetrofitFactory;
import com.superapp.ui.screens.alerts.AlertsVM;
import com.superapp.ui.screens.alerts.AlertsVM_HiltModules;
import com.superapp.ui.screens.common.AuthViewModel;
import com.superapp.ui.screens.common.AuthViewModel_HiltModules;
import com.superapp.ui.screens.detail.LocationViewModel;
import com.superapp.ui.screens.detail.LocationViewModel_HiltModules;
import com.superapp.ui.screens.favorites.FavoritesVM;
import com.superapp.ui.screens.favorites.FavoritesVM_HiltModules;
import com.superapp.ui.screens.history.HistoryVM;
import com.superapp.ui.screens.history.HistoryVM_HiltModules;
import com.superapp.ui.screens.home.HomeViewModel;
import com.superapp.ui.screens.home.HomeViewModel_HiltModules;
import com.superapp.ui.screens.list.ListsViewModel;
import com.superapp.ui.screens.list.ListsViewModel_HiltModules;
import com.superapp.ui.screens.profile.ProfileVM;
import com.superapp.ui.screens.profile.ProfileVM_HiltModules;
import com.superapp.ui.screens.quote.QuoteViewModel;
import com.superapp.ui.screens.quote.QuoteViewModel_HiltModules;
import com.superapp.ui.screens.search.SearchViewModel;
import com.superapp.ui.screens.search.SearchViewModel_HiltModules;
import com.superapp.ui.screens.splash.SplashViewModel;
import com.superapp.ui.screens.splash.SplashViewModel_HiltModules;
import com.superapp.util.LocationProvider;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.IdentifierNameString;
import dagger.internal.KeepFieldType;
import dagger.internal.LazyClassKeyMap;
import dagger.internal.MapBuilder;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;
import kotlinx.serialization.json.Json;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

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
public final class DaggerSuperApp_HiltComponents_SingletonC {
  private DaggerSuperApp_HiltComponents_SingletonC() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private ApplicationContextModule applicationContextModule;

    private Builder() {
    }

    public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
      this.applicationContextModule = Preconditions.checkNotNull(applicationContextModule);
      return this;
    }

    public SuperApp_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements SuperApp_HiltComponents.ActivityRetainedC.Builder {
    private final SingletonCImpl singletonCImpl;

    private SavedStateHandleHolder savedStateHandleHolder;

    private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ActivityRetainedCBuilder savedStateHandleHolder(
        SavedStateHandleHolder savedStateHandleHolder) {
      this.savedStateHandleHolder = Preconditions.checkNotNull(savedStateHandleHolder);
      return this;
    }

    @Override
    public SuperApp_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements SuperApp_HiltComponents.ActivityC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private Activity activity;

    private ActivityCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ActivityCBuilder activity(Activity activity) {
      this.activity = Preconditions.checkNotNull(activity);
      return this;
    }

    @Override
    public SuperApp_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements SuperApp_HiltComponents.FragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private Fragment fragment;

    private FragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public FragmentCBuilder fragment(Fragment fragment) {
      this.fragment = Preconditions.checkNotNull(fragment);
      return this;
    }

    @Override
    public SuperApp_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements SuperApp_HiltComponents.ViewWithFragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private View view;

    private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;
    }

    @Override
    public ViewWithFragmentCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public SuperApp_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements SuperApp_HiltComponents.ViewC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private View view;

    private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public ViewCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public SuperApp_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements SuperApp_HiltComponents.ViewModelC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private SavedStateHandle savedStateHandle;

    private ViewModelLifecycle viewModelLifecycle;

    private ViewModelCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
      this.savedStateHandle = Preconditions.checkNotNull(handle);
      return this;
    }

    @Override
    public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
      this.viewModelLifecycle = Preconditions.checkNotNull(viewModelLifecycle);
      return this;
    }

    @Override
    public SuperApp_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements SuperApp_HiltComponents.ServiceC.Builder {
    private final SingletonCImpl singletonCImpl;

    private Service service;

    private ServiceCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ServiceCBuilder service(Service service) {
      this.service = Preconditions.checkNotNull(service);
      return this;
    }

    @Override
    public SuperApp_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends SuperApp_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    private ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends SuperApp_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    private FragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        Fragment fragmentParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return activityCImpl.getHiltInternalFactoryFactory();
    }

    @Override
    public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
      return new ViewWithFragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl);
    }
  }

  private static final class ViewCImpl extends SuperApp_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    private ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends SuperApp_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectMainActivity(MainActivity mainActivity) {
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(MapBuilder.<String, Boolean>newMapBuilder(11).put(LazyClassKeyProvider.com_superapp_ui_screens_alerts_AlertsVM, AlertsVM_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_superapp_ui_screens_common_AuthViewModel, AuthViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_superapp_ui_screens_favorites_FavoritesVM, FavoritesVM_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_superapp_ui_screens_history_HistoryVM, HistoryVM_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_superapp_ui_screens_home_HomeViewModel, HomeViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_superapp_ui_screens_list_ListsViewModel, ListsViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_superapp_ui_screens_detail_LocationViewModel, LocationViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_superapp_ui_screens_profile_ProfileVM, ProfileVM_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_superapp_ui_screens_quote_QuoteViewModel, QuoteViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_superapp_ui_screens_search_SearchViewModel, SearchViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_superapp_ui_screens_splash_SplashViewModel, SplashViewModel_HiltModules.KeyModule.provide()).build());
    }

    @Override
    public ViewModelComponentBuilder getViewModelComponentBuilder() {
      return new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public FragmentComponentBuilder fragmentComponentBuilder() {
      return new FragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public ViewComponentBuilder viewComponentBuilder() {
      return new ViewCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_superapp_ui_screens_favorites_FavoritesVM = "com.superapp.ui.screens.favorites.FavoritesVM";

      static String com_superapp_ui_screens_detail_LocationViewModel = "com.superapp.ui.screens.detail.LocationViewModel";

      static String com_superapp_ui_screens_profile_ProfileVM = "com.superapp.ui.screens.profile.ProfileVM";

      static String com_superapp_ui_screens_quote_QuoteViewModel = "com.superapp.ui.screens.quote.QuoteViewModel";

      static String com_superapp_ui_screens_common_AuthViewModel = "com.superapp.ui.screens.common.AuthViewModel";

      static String com_superapp_ui_screens_home_HomeViewModel = "com.superapp.ui.screens.home.HomeViewModel";

      static String com_superapp_ui_screens_list_ListsViewModel = "com.superapp.ui.screens.list.ListsViewModel";

      static String com_superapp_ui_screens_search_SearchViewModel = "com.superapp.ui.screens.search.SearchViewModel";

      static String com_superapp_ui_screens_history_HistoryVM = "com.superapp.ui.screens.history.HistoryVM";

      static String com_superapp_ui_screens_splash_SplashViewModel = "com.superapp.ui.screens.splash.SplashViewModel";

      static String com_superapp_ui_screens_alerts_AlertsVM = "com.superapp.ui.screens.alerts.AlertsVM";

      @KeepFieldType
      FavoritesVM com_superapp_ui_screens_favorites_FavoritesVM2;

      @KeepFieldType
      LocationViewModel com_superapp_ui_screens_detail_LocationViewModel2;

      @KeepFieldType
      ProfileVM com_superapp_ui_screens_profile_ProfileVM2;

      @KeepFieldType
      QuoteViewModel com_superapp_ui_screens_quote_QuoteViewModel2;

      @KeepFieldType
      AuthViewModel com_superapp_ui_screens_common_AuthViewModel2;

      @KeepFieldType
      HomeViewModel com_superapp_ui_screens_home_HomeViewModel2;

      @KeepFieldType
      ListsViewModel com_superapp_ui_screens_list_ListsViewModel2;

      @KeepFieldType
      SearchViewModel com_superapp_ui_screens_search_SearchViewModel2;

      @KeepFieldType
      HistoryVM com_superapp_ui_screens_history_HistoryVM2;

      @KeepFieldType
      SplashViewModel com_superapp_ui_screens_splash_SplashViewModel2;

      @KeepFieldType
      AlertsVM com_superapp_ui_screens_alerts_AlertsVM2;
    }
  }

  private static final class ViewModelCImpl extends SuperApp_HiltComponents.ViewModelC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<AlertsVM> alertsVMProvider;

    private Provider<AuthViewModel> authViewModelProvider;

    private Provider<FavoritesVM> favoritesVMProvider;

    private Provider<HistoryVM> historyVMProvider;

    private Provider<HomeViewModel> homeViewModelProvider;

    private Provider<ListsViewModel> listsViewModelProvider;

    private Provider<LocationViewModel> locationViewModelProvider;

    private Provider<ProfileVM> profileVMProvider;

    private Provider<QuoteViewModel> quoteViewModelProvider;

    private Provider<SearchViewModel> searchViewModelProvider;

    private Provider<SplashViewModel> splashViewModelProvider;

    private ViewModelCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam,
        ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;

      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    private HistoryRepository historyRepository() {
      return new HistoryRepository(singletonCImpl.provideApiProvider.get());
    }

    private ChainsRepository chainsRepository() {
      return new ChainsRepository(singletonCImpl.provideApiProvider.get());
    }

    private LocationProvider locationProvider() {
      return new LocationProvider(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));
    }

    private QuoteRepository quoteRepository() {
      return new QuoteRepository(singletonCImpl.provideApiProvider.get());
    }

    private SearchRepository searchRepository() {
      return new SearchRepository(singletonCImpl.provideApiProvider.get());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.alertsVMProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.authViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.favoritesVMProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.historyVMProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.homeViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
      this.listsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 5);
      this.locationViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 6);
      this.profileVMProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 7);
      this.quoteViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 8);
      this.searchViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 9);
      this.splashViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 10);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(MapBuilder.<String, javax.inject.Provider<ViewModel>>newMapBuilder(11).put(LazyClassKeyProvider.com_superapp_ui_screens_alerts_AlertsVM, ((Provider) alertsVMProvider)).put(LazyClassKeyProvider.com_superapp_ui_screens_common_AuthViewModel, ((Provider) authViewModelProvider)).put(LazyClassKeyProvider.com_superapp_ui_screens_favorites_FavoritesVM, ((Provider) favoritesVMProvider)).put(LazyClassKeyProvider.com_superapp_ui_screens_history_HistoryVM, ((Provider) historyVMProvider)).put(LazyClassKeyProvider.com_superapp_ui_screens_home_HomeViewModel, ((Provider) homeViewModelProvider)).put(LazyClassKeyProvider.com_superapp_ui_screens_list_ListsViewModel, ((Provider) listsViewModelProvider)).put(LazyClassKeyProvider.com_superapp_ui_screens_detail_LocationViewModel, ((Provider) locationViewModelProvider)).put(LazyClassKeyProvider.com_superapp_ui_screens_profile_ProfileVM, ((Provider) profileVMProvider)).put(LazyClassKeyProvider.com_superapp_ui_screens_quote_QuoteViewModel, ((Provider) quoteViewModelProvider)).put(LazyClassKeyProvider.com_superapp_ui_screens_search_SearchViewModel, ((Provider) searchViewModelProvider)).put(LazyClassKeyProvider.com_superapp_ui_screens_splash_SplashViewModel, ((Provider) splashViewModelProvider)).build());
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return Collections.<Class<?>, Object>emptyMap();
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_superapp_ui_screens_detail_LocationViewModel = "com.superapp.ui.screens.detail.LocationViewModel";

      static String com_superapp_ui_screens_search_SearchViewModel = "com.superapp.ui.screens.search.SearchViewModel";

      static String com_superapp_ui_screens_quote_QuoteViewModel = "com.superapp.ui.screens.quote.QuoteViewModel";

      static String com_superapp_ui_screens_alerts_AlertsVM = "com.superapp.ui.screens.alerts.AlertsVM";

      static String com_superapp_ui_screens_history_HistoryVM = "com.superapp.ui.screens.history.HistoryVM";

      static String com_superapp_ui_screens_common_AuthViewModel = "com.superapp.ui.screens.common.AuthViewModel";

      static String com_superapp_ui_screens_profile_ProfileVM = "com.superapp.ui.screens.profile.ProfileVM";

      static String com_superapp_ui_screens_favorites_FavoritesVM = "com.superapp.ui.screens.favorites.FavoritesVM";

      static String com_superapp_ui_screens_home_HomeViewModel = "com.superapp.ui.screens.home.HomeViewModel";

      static String com_superapp_ui_screens_list_ListsViewModel = "com.superapp.ui.screens.list.ListsViewModel";

      static String com_superapp_ui_screens_splash_SplashViewModel = "com.superapp.ui.screens.splash.SplashViewModel";

      @KeepFieldType
      LocationViewModel com_superapp_ui_screens_detail_LocationViewModel2;

      @KeepFieldType
      SearchViewModel com_superapp_ui_screens_search_SearchViewModel2;

      @KeepFieldType
      QuoteViewModel com_superapp_ui_screens_quote_QuoteViewModel2;

      @KeepFieldType
      AlertsVM com_superapp_ui_screens_alerts_AlertsVM2;

      @KeepFieldType
      HistoryVM com_superapp_ui_screens_history_HistoryVM2;

      @KeepFieldType
      AuthViewModel com_superapp_ui_screens_common_AuthViewModel2;

      @KeepFieldType
      ProfileVM com_superapp_ui_screens_profile_ProfileVM2;

      @KeepFieldType
      FavoritesVM com_superapp_ui_screens_favorites_FavoritesVM2;

      @KeepFieldType
      HomeViewModel com_superapp_ui_screens_home_HomeViewModel2;

      @KeepFieldType
      ListsViewModel com_superapp_ui_screens_list_ListsViewModel2;

      @KeepFieldType
      SplashViewModel com_superapp_ui_screens_splash_SplashViewModel2;
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final ViewModelCImpl viewModelCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          ViewModelCImpl viewModelCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.viewModelCImpl = viewModelCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.superapp.ui.screens.alerts.AlertsVM 
          return (T) new AlertsVM(viewModelCImpl.historyRepository());

          case 1: // com.superapp.ui.screens.common.AuthViewModel 
          return (T) new AuthViewModel(singletonCImpl.authRepositoryProvider.get());

          case 2: // com.superapp.ui.screens.favorites.FavoritesVM 
          return (T) new FavoritesVM(viewModelCImpl.historyRepository());

          case 3: // com.superapp.ui.screens.history.HistoryVM 
          return (T) new HistoryVM(viewModelCImpl.historyRepository());

          case 4: // com.superapp.ui.screens.home.HomeViewModel 
          return (T) new HomeViewModel(singletonCImpl.listRepositoryProvider.get(), viewModelCImpl.chainsRepository(), viewModelCImpl.locationProvider());

          case 5: // com.superapp.ui.screens.list.ListsViewModel 
          return (T) new ListsViewModel(singletonCImpl.listRepositoryProvider.get());

          case 6: // com.superapp.ui.screens.detail.LocationViewModel 
          return (T) new LocationViewModel(viewModelCImpl.locationProvider());

          case 7: // com.superapp.ui.screens.profile.ProfileVM 
          return (T) new ProfileVM(singletonCImpl.authRepositoryProvider.get());

          case 8: // com.superapp.ui.screens.quote.QuoteViewModel 
          return (T) new QuoteViewModel(viewModelCImpl.quoteRepository(), viewModelCImpl.locationProvider());

          case 9: // com.superapp.ui.screens.search.SearchViewModel 
          return (T) new SearchViewModel(viewModelCImpl.searchRepository());

          case 10: // com.superapp.ui.screens.splash.SplashViewModel 
          return (T) new SplashViewModel(singletonCImpl.authRepositoryProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends SuperApp_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    private Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    private ActivityRetainedCImpl(SingletonCImpl singletonCImpl,
        SavedStateHandleHolder savedStateHandleHolderParam) {
      this.singletonCImpl = singletonCImpl;

      initialize(savedStateHandleHolderParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandleHolder savedStateHandleHolderParam) {
      this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider(new SwitchingProvider<ActivityRetainedLifecycle>(singletonCImpl, activityRetainedCImpl, 0));
    }

    @Override
    public ActivityComponentBuilder activityComponentBuilder() {
      return new ActivityCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
      return provideActivityRetainedLifecycleProvider.get();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // dagger.hilt.android.ActivityRetainedLifecycle 
          return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ServiceCImpl extends SuperApp_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends SuperApp_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<Json> provideJsonProvider;

    private Provider<AuthStore> authStoreProvider;

    private Provider<OkHttpClient> provideOkHttpProvider;

    private Provider<Retrofit> provideRetrofitProvider;

    private Provider<SuperApi> provideApiProvider;

    private Provider<AuthRepository> authRepositoryProvider;

    private Provider<ListRepository> listRepositoryProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.provideJsonProvider = DoubleCheck.provider(new SwitchingProvider<Json>(singletonCImpl, 2));
      this.authStoreProvider = DoubleCheck.provider(new SwitchingProvider<AuthStore>(singletonCImpl, 4));
      this.provideOkHttpProvider = DoubleCheck.provider(new SwitchingProvider<OkHttpClient>(singletonCImpl, 3));
      this.provideRetrofitProvider = DoubleCheck.provider(new SwitchingProvider<Retrofit>(singletonCImpl, 1));
      this.provideApiProvider = DoubleCheck.provider(new SwitchingProvider<SuperApi>(singletonCImpl, 0));
      this.authRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<AuthRepository>(singletonCImpl, 5));
      this.listRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<ListRepository>(singletonCImpl, 6));
    }

    @Override
    public void injectSuperApp(SuperApp superApp) {
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return Collections.<Boolean>emptySet();
    }

    @Override
    public ActivityRetainedComponentBuilder retainedComponentBuilder() {
      return new ActivityRetainedCBuilder(singletonCImpl);
    }

    @Override
    public ServiceComponentBuilder serviceComponentBuilder() {
      return new ServiceCBuilder(singletonCImpl);
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.superapp.data.api.SuperApi 
          return (T) NetworkModule_ProvideApiFactory.provideApi(singletonCImpl.provideRetrofitProvider.get());

          case 1: // retrofit2.Retrofit 
          return (T) NetworkModule_ProvideRetrofitFactory.provideRetrofit(singletonCImpl.provideJsonProvider.get(), singletonCImpl.provideOkHttpProvider.get());

          case 2: // kotlinx.serialization.json.Json 
          return (T) NetworkModule_ProvideJsonFactory.provideJson();

          case 3: // okhttp3.OkHttpClient 
          return (T) NetworkModule_ProvideOkHttpFactory.provideOkHttp(singletonCImpl.authStoreProvider.get());

          case 4: // com.superapp.data.local.datastore.AuthStore 
          return (T) new AuthStore(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 5: // com.superapp.data.repository.AuthRepository 
          return (T) new AuthRepository(singletonCImpl.provideApiProvider.get(), singletonCImpl.authStoreProvider.get());

          case 6: // com.superapp.data.repository.ListRepository 
          return (T) new ListRepository(singletonCImpl.provideApiProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
