package com.palmah.composeweatherapp.domain.usecase

import com.palmah.composeweatherapp.domain.model.Place
import com.palmah.composeweatherapp.domain.model.Weather
import com.palmah.composeweatherapp.domain.repository.ILocalWeatherRepo
import com.palmah.composeweatherapp.domain.repository.IPlacesRepo
import kotlinx.coroutines.delay

class WeatherListUseCase(val localWeatherRepo: ILocalWeatherRepo, private val cityRepo: IPlacesRepo) {

    suspend fun getWeatherList() : List<Weather> {
        return localWeatherRepo.getWeatherList().ifEmpty {
            localWeatherRepo.getDefaultWeatherList().let { defaultWeatherList ->
                localWeatherRepo.setWeatherList(defaultWeatherList)
                delay(500)
                localWeatherRepo.getWeatherList()
            }
        }
    }

    suspend fun getPlaceSuggestions(cityName : String) : List<Place> {
        return cityRepo.getPlaceSuggestions(cityName)
    }
}