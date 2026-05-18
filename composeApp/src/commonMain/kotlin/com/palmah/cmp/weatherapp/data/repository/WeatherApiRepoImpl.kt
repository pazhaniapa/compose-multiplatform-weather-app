package com.palmah.composeweatherapp.data.repository

import co.touchlab.kermit.Logger
import com.palmah.composeweatherapp.common.WEATHER_API_KEY
import com.palmah.composeweatherapp.data.remote.WeatherApiClient
import com.palmah.composeweatherapp.data.remote.dto.getWeather
import com.palmah.composeweatherapp.domain.model.Errors
import com.palmah.composeweatherapp.domain.model.Place
import com.palmah.composeweatherapp.domain.model.Weather
import com.palmah.composeweatherapp.domain.model.WeatherApiError
import com.palmah.composeweatherapp.domain.repository.IWeatherRepo

class WeatherApiRepoImpl : IWeatherRepo {
    val TAG = "WeatherRepoImpl"
    override suspend fun getWeather(place: Place): Weather? {
        val weatherApi = WeatherApiClient.weatherApiService
        try {
            Logger.d(tag = TAG, throwable =  null, messageString = "Fetching weather for city: ${place.city}")
            return weatherApi.getWeather(place.city, WEATHER_API_KEY).getWeather().apply {
                this.place = place
            }
        }catch (e : Exception){
            Logger.e(tag = TAG, throwable = e, messageString = "Error fetching weather for city: ${place.city} - ${e.message}")
            return null
        }
    }

    override suspend fun getWeatherInfo(place: Place): Result<Weather> {
        val weatherApi = WeatherApiClient.weatherApiService
        try {
            Logger.d(tag = TAG, throwable =  null, messageString = "Fetching weather for city: ${place.city}")
            val weather = weatherApi.getWeather(place.city, WEATHER_API_KEY).getWeather().apply {
                this.place = place
            }
            return Result.success(weather)
        }catch (e : Exception){
            Logger.e(tag = TAG, throwable = e, messageString = "Error fetching weather for city: ${place.city} - ${e.message}")
            return Result.failure(WeatherApiError(errorMessage = Errors.DATA_NOT_AVAILABLE.name, error = e))
        }
    }
}