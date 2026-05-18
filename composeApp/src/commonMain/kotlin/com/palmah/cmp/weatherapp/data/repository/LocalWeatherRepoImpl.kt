package com.palmah.composeweatherapp.data.repository

import com.palmah.composeweatherapp.data.helpers.CitiesWeatherHelper
import com.palmah.composeweatherapp.domain.model.Weather
import com.palmah.composeweatherapp.domain.repository.ILocalWeatherRepo
import com.russhwolf.settings.Settings
import kotlinx.serialization.json.Json

class LocalWeatherRepoImpl : ILocalWeatherRepo {
    private val settings: Settings = Settings()
    private val weatherListKey = "weather_list_key_3"

    override suspend fun getDefaultWeatherList(): List<Weather> {
        return CitiesWeatherHelper.getDefaultWeatherForCities()
    }

    override suspend fun getWeatherList(): List<Weather> {
        return try {
            settings.getString(weatherListKey, "[]").let {
                Json.decodeFromString<List<Weather>>(it)
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    override suspend fun setWeatherInfo(weather: Weather): Boolean {
        return try {
            settings.getString(weatherListKey, "").let { weatherListString ->
                if (weatherListString.isNotEmpty()) {
                    val weatherList =
                        Json.decodeFromString<List<Weather>>(weatherListString).toMutableList()
                    val existingIndex = weatherList.indexOfFirst { it.cityName == weather.cityName }
                    if (existingIndex != -1) {
                        weatherList[existingIndex] = weather
                    } else {
                        //weatherList.add(weather)
                        weatherList.add(0, weather)
                    }
                    Json.encodeToString(weatherList).let { updatedWeatherListString ->
                        settings.putString(weatherListKey, updatedWeatherListString)
                        true
                    }
                } else {
                    false
                }
            }
        } catch (e: Exception) {
            false
        }
    }

    override suspend fun setWeatherList(weatherList: List<Weather>): Boolean {
        return try {
            Json.encodeToString(weatherList).let { weatherListString ->
                settings.putString(weatherListKey, weatherListString)
                true
            }
        } catch (e: Exception) {
            false
        }
    }

    override suspend fun clearWeatherList(): Boolean {
        return try {
            settings.clear()
            true
        }catch (e : Exception){
            false
        }
    }
}