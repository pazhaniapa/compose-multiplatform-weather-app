package com.palmah.composeweatherapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.palmah.composeweatherapp.domain.model.Country
import com.palmah.composeweatherapp.domain.model.Place
import com.palmah.composeweatherapp.presentation.state.WeatherFilterUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class WeatherFilterViewModel : ViewModel() {
    private val _weatherFilterUiState = MutableStateFlow(WeatherFilterUiState(emptyList(), emptyList()))
    val weatherFilterUiState : StateFlow<WeatherFilterUiState> = _weatherFilterUiState.asStateFlow()

    init {
        getFilterItems()
        setSelectedPlaces(listOf(Place(country = Country.India.name),Place(country = Country.USA.name)))
    }

    fun getFilterItems() {
        val filterItems = getWeatherFilterItems()
        _weatherFilterUiState.value = _weatherFilterUiState.value.copy(places = filterItems)
    }

    fun onPlaceSelected(place: Place, isSelected: Boolean) {
        val currentSelectedPlaces = _weatherFilterUiState.value.selectedPlaces.toMutableList()
        if(isSelected && !currentSelectedPlaces.contains(place)) {
            currentSelectedPlaces.add(place)
        } else {
            currentSelectedPlaces.remove(place)
        }
        _weatherFilterUiState.value = _weatherFilterUiState.value.copy(selectedPlaces = currentSelectedPlaces)
    }

    private fun setSelectedPlaces(places: List<Place>) {
        _weatherFilterUiState.value = _weatherFilterUiState.value.copy(selectedPlaces = places)
    }

    private fun getWeatherFilterItems() : List<Place> {
        return listOf(Place(country = Country.India.name), Place(country = Country.USA.name), Place(country = Country.Others.name))
    }
}