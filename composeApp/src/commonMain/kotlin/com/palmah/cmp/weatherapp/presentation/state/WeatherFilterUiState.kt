package com.palmah.composeweatherapp.presentation.state

import com.palmah.composeweatherapp.domain.model.Place

data class WeatherFilterUiState(val places : List<Place>, val selectedPlaces : List<Place>)