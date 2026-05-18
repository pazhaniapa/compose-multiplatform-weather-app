package com.palmah.composeweatherapp.data.remote.dto

import com.palmah.composeweatherapp.common.utils.UnitsConversionHelper
import kotlinx.serialization.Serializable

@Serializable
data class WeatherDto(
    val location: Location,
    val current: Current
)

@Serializable
data class Location(
    val name: String,
    val region: String,
    val country: String,
    val lat: Double,
    val lon: Double,
    val tz_id: String,
    val localtime_epoch: Long,
    val localtime: String
)

@Serializable
data class Current(
    val last_updated_epoch: Long,
    val last_updated: String,
    val temp_c: Double,
    val temp_f: Double,
    val is_day: Int,
    val condition: Condition,
    val wind_mph: Double,
    val wind_kph: Double,
    val wind_degree: Int,
    val wind_dir: String,
    val pressure_mb: Double,
    val pressure_in: Double,
    val precip_mm: Double,
    val precip_in: Double,
    val humidity: Int,
    val cloud: Int,
    val feelslike_c: Double,
    val feelslike_f: Double,
    val windchill_c: Double,
    val windchill_f: Double,
    val heatindex_c: Double,
    val heatindex_f: Double,
    val dewpoint_c: Double,
    val dewpoint_f: Double,
    val vis_km: Double,
    val vis_miles: Double,
    val uv: Double,
    val gust_mph: Double,
    val gust_kph: Double,
    val short_rad: Double? = null,
    val diff_rad: Double? = null,
    val dni: Double? = null,
    val gti: Double? = null
)

@Serializable
data class Condition(
    val text: String,
    val icon: String,
    val code: Int
)

fun WeatherDto.getWeather(): com.palmah.composeweatherapp.domain.model.Weather {
    return com.palmah.composeweatherapp.domain.model.Weather(
        cityName = this.location.name,
        tempInC = this.current.temp_c,
        description = this.current.condition.text,
        windSpeedInKmph = this.current.wind_kph,
        humidity = this.current.humidity,
        pressureInHpa = UnitsConversionHelper.milliBarsToHpa(this.current.pressure_mb).toInt(),
        visibilityInKm = this.current.vis_km.toInt(),
        location = this.location.name,
        lastUpdatedTimeMillsUTC = this.current.last_updated_epoch * 1000L
    )

}