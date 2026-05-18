package com.palmah.composeweatherapp.data.remote

import com.palmah.composeweatherapp.common.OPEN_WEATHER_API_BASE_URL
import de.jensklingenberg.ktorfit.Ktorfit
import io.ktor.client.HttpClient

expect fun httpClient() : HttpClient

object OpenWeatherApiClient {

    private val ktorFit = Ktorfit.Builder().baseUrl(OPEN_WEATHER_API_BASE_URL).httpClient(httpClient()).build()

    val openWeatherApiService = ktorFit.createOpenWeatherApi()
}