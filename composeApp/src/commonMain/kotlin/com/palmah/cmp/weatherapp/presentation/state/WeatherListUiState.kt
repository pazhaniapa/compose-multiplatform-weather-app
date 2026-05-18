package com.palmah.composeweatherapp.presentation.state

import com.palmah.composeweatherapp.domain.model.Place

data class WeatherListUiState(
    val place: Place = Place(),
    val location: String = "",
    val temperature: String = "",
    val description: String = "",
    val windSpeed: String = "",
    val lastUpdatedValue: String = "",
    val showFiltersBottomSheet : Boolean = false
)