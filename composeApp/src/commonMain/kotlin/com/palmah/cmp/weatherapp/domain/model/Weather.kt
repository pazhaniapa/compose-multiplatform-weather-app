package com.palmah.composeweatherapp.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Weather(
    var place: Place = Place(),
    val cityName: String = "",
    val tempInC: Double = 0.0,
    val description: String = "",
    val windSpeedInKmph: Double = 0.0,
    val humidity: Int = 0,
    val pressureInHpa: Int = 0,
    val visibilityInKm: Int = 0,
    val location: String = "",
    val lastUpdatedTimeMillsUTC : Long = 0L
)