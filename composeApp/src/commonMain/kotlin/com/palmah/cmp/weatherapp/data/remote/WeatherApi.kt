package com.palmah.composeweatherapp.data.remote

import com.palmah.composeweatherapp.data.remote.dto.WeatherDto
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.Query

interface WeatherApi {
    @GET("v1/current.json")
    suspend fun getWeather(@Query("q") city: String, @Query("key") apiKey : String): WeatherDto
}