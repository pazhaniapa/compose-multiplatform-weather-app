package com.palmah.composeweatherapp.presentation.state

data class WeatherInfoUiState(
    val cityName: String = "",
    val temperature: String = "",
    val description: String = "",
    val windSpeed: String = "",
    val humidity: String = "",
    val pressure: String = "",
    val visibility: String = "",
    val location : String = "",
    val lastUpdatedValue: String = "",
    val isLoading : Boolean = false
)