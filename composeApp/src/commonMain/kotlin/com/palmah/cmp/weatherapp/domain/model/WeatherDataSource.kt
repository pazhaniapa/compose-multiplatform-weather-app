package com.palmah.composeweatherapp.domain.model

enum class WeatherDataSource(val displayName: String) {
    WeatherApi("WeatherApi"),
    OpenWeatherMap("OpenWeatherMap")
}