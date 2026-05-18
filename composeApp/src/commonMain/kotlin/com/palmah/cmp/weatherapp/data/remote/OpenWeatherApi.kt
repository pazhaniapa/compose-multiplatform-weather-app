package com.palmah.composeweatherapp.data.remote

import com.palmah.composeweatherapp.data.remote.dto.OpenWeatherDto
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.Query

interface OpenWeatherApi {

    @GET("data/2.5/weather?")
    suspend fun getWeather(@Query("q") city : String, @Query("appid") apiKey : String) : OpenWeatherDto

    @GET("data/2.5/weather?")
     fun getWeather2(@Query("q") city : String, @Query("appid") apiKey : String) : OpenWeatherDto

   /* @GET("posts")
    suspend fun getPosts(): List<Weather>*/
}