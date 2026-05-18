package com.palmah.composeweatherapp.presentation.navigation

import com.palmah.composeweatherapp.domain.model.Place
import kotlinx.serialization.Serializable

@Serializable
data class WeatherInfoScreenRoute(val city: String, val country : String)
