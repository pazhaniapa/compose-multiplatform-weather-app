package com.palmah.composeweatherapp.domain.repository

import com.palmah.composeweatherapp.domain.model.Weather

interface ILocalWeatherRepo {
    suspend fun getDefaultWeatherList() : List<Weather>

    suspend fun getWeatherList() : List<Weather>

    suspend fun setWeatherInfo(weather: Weather) : Boolean

    suspend fun setWeatherList(weatherList: List<Weather>) : Boolean

    suspend fun clearWeatherList() : Boolean
}