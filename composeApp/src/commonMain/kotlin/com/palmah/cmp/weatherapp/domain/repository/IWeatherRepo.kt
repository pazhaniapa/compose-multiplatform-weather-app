package com.palmah.composeweatherapp.domain.repository

import com.palmah.composeweatherapp.domain.model.Place
import com.palmah.composeweatherapp.domain.model.Weather

interface IWeatherRepo {
    suspend fun getWeather(place : Place) : Weather?

    suspend fun getWeatherInfo(place : Place) : Result<Weather>
}