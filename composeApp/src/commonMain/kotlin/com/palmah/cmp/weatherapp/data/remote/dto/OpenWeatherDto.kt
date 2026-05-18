package com.palmah.composeweatherapp.data.remote.dto

import com.palmah.composeweatherapp.common.utils.UnitsConversionHelper
import com.palmah.composeweatherapp.domain.model.Place
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

@Serializable
data class OpenWeatherDto(
    val coord: Coord,
    val weather: List<Weather>,
    val base: String,
    val main: Main,
    @SerialName("visibility")
    val visibilityInMeters: Int,
    val wind: Wind,
    val clouds: Clouds,
    val dt: Long,
    val sys: Sys,
    val timezone: Int,
    val id: Long,
    val name: String,
    val cod: Int
)

@Serializable
data class Coord(
    val lon: Double,
    val lat: Double
)

@Serializable
data class Weather(
    val id: Int,
    val main: String,
    val description: String,
    val icon: String
)

@Serializable
data class Main(
    @SerialName("temp")
    val tempInKelvin: Double,
    val feels_like: Double,
    val temp_min: Double,
    val temp_max: Double,
    val pressure: Int,
    val humidity: Int,
    val sea_level: Int,
    val grnd_level: Int
)

@Serializable
data class Wind(
    @SerialName("speed")
    val speedInMs: Double,
    val deg: Int,
    //val gust: Double
)

@Serializable
data class Clouds(
    val all: Int
)

@Serializable
data class Sys(
    val country: String,
    val sunrise: Long,
    val sunset: Long
)

@OptIn(ExperimentalTime::class)
fun OpenWeatherDto.getWeather(): com.palmah.composeweatherapp.domain.model.Weather {
    return com.palmah.composeweatherapp.domain.model.Weather(
        cityName = this.name,
        tempInC = UnitsConversionHelper.kelvinToCelsius(this.main.tempInKelvin) ,
        description = if(this.weather.isNotEmpty()) this.weather[0].description else "",
        windSpeedInKmph = UnitsConversionHelper.msToKmh(this.wind.speedInMs),
        humidity = this.main.humidity,
        pressureInHpa = this.main.pressure,
        visibilityInKm = UnitsConversionHelper.metersToKilometers(this.visibilityInMeters).toInt() ,
        location = this.name,
        lastUpdatedTimeMillsUTC = Clock.System.now().toEpochMilliseconds()
    )

}