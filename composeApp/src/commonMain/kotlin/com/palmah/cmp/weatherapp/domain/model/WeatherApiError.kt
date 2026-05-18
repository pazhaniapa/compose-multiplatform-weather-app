package com.palmah.composeweatherapp.domain.model

class WeatherApiError(
    val errorCode: Int = 0,
    val errorMessage: String = "",
    val error: Throwable? = null
) : Throwable(errorMessage, error)