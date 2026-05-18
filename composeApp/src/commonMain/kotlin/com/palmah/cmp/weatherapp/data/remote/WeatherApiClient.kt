package com.palmah.composeweatherapp.data.remote

import com.palmah.composeweatherapp.common.OPEN_WEATHER_API_BASE_URL
import com.palmah.composeweatherapp.common.WEATHER_API_BASE_URL
import de.jensklingenberg.ktorfit.Ktorfit

object WeatherApiClient {
    private val ktorFit = Ktorfit.Builder().baseUrl(WEATHER_API_BASE_URL).httpClient(httpClient()).build()

    val weatherApiService = ktorFit.createWeatherApi()
}