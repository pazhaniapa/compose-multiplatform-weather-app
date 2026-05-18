package com.palmah.composeweatherapp.di

import com.palmah.composeweatherapp.data.repository.PlacesRepoImpl
import com.palmah.composeweatherapp.data.repository.LocalWeatherRepoImpl
import com.palmah.composeweatherapp.data.repository.OpenWeatherRepoImpl
import com.palmah.composeweatherapp.data.repository.WeatherApiRepoImpl
import com.palmah.composeweatherapp.domain.repository.IPlacesRepo
import com.palmah.composeweatherapp.domain.repository.ILocalWeatherRepo
import com.palmah.composeweatherapp.domain.repository.IWeatherRepo
import com.palmah.composeweatherapp.domain.usecase.SettingsUseCase
import com.palmah.composeweatherapp.domain.usecase.WeatherInfoUseCase
import com.palmah.composeweatherapp.domain.usecase.WeatherListUseCase
import com.palmah.composeweatherapp.presentation.ui.WeatherFilterBottomSheet
import com.palmah.composeweatherapp.presentation.viewmodel.SettingsViewModel
import com.palmah.composeweatherapp.presentation.viewmodel.WeatherFilterViewModel
import com.palmah.composeweatherapp.presentation.viewmodel.WeatherInfoViewModel
import com.palmah.composeweatherapp.presentation.viewmodel.WeatherListViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.core.qualifier.named
import org.koin.dsl.module

val appModule = module {


    //repositories
    factory<IWeatherRepo>(named("openWeatherApi")) { OpenWeatherRepoImpl() }
    factory<IWeatherRepo>(named("weatherApi")) { WeatherApiRepoImpl() }
    factory<IPlacesRepo>{ PlacesRepoImpl() }
    factory<ILocalWeatherRepo> { LocalWeatherRepoImpl() }


    //UseCases
    factory { WeatherListUseCase(get(), get()) }
    //factory { WeatherInfoUseCase(get(named("openWeatherApi")), get()) }
    //factory { WeatherInfoUseCase(get(named("weatherApi")), get()) }
    factory { WeatherInfoUseCase(get(), get()) }
    factory { SettingsUseCase() }

    //ViewModels
    viewModel { WeatherListViewModel(get()) }
    viewModel { WeatherInfoViewModel(get(), get()) }
    viewModel { WeatherFilterViewModel() }
    viewModel { SettingsViewModel(settingsUseCase =  get()) }
}