package com.palmah.composeweatherapp.domain.usecase

import com.palmah.composeweatherapp.domain.model.Place
import com.palmah.composeweatherapp.domain.model.Weather
import com.palmah.composeweatherapp.domain.model.WeatherDataSource
import com.palmah.composeweatherapp.domain.repository.ILocalWeatherRepo
import com.palmah.composeweatherapp.domain.repository.IWeatherRepo
import org.koin.core.component.KoinComponent
import org.koin.core.component.get
import org.koin.core.qualifier.named

class WeatherInfoUseCase(
    private val localWeatherRepo: ILocalWeatherRepo,
    private val settingsUseCase: SettingsUseCase
) : KoinComponent {
    private val selectedWeatherDataSource =
        settingsUseCase.getWeatherDataSource()

    private val weatherRepo: IWeatherRepo = when (selectedWeatherDataSource) {
        WeatherDataSource.WeatherApi.name -> get(named("weatherApi"))
        WeatherDataSource.OpenWeatherMap.name -> get(named("openWeatherApi"))
        else -> get(named("openWeatherApi"))
    }

    suspend fun getWeatherInfo(place: Place): Weather? =
        weatherRepo.getWeather(place)?.also { weather ->
            localWeatherRepo.setWeatherInfo(weather)
        }

    suspend fun getWeatherResult(place: Place): Result<Weather> =
        weatherRepo.getWeatherInfo(place).also { weather ->
            weather.getOrNull()?.let {
                localWeatherRepo.setWeatherInfo(it)
            }
        }
}