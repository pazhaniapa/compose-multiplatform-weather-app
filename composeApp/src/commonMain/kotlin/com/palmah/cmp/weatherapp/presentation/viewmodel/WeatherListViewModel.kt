package com.palmah.composeweatherapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.palmah.composeweatherapp.common.utils.DateUtil
import com.palmah.composeweatherapp.domain.model.Country
import com.palmah.composeweatherapp.domain.model.Place
import com.palmah.composeweatherapp.domain.usecase.WeatherListUseCase
import com.palmah.composeweatherapp.presentation.state.SearchUiState
import com.palmah.composeweatherapp.presentation.state.WeatherListScreenState
import com.palmah.composeweatherapp.presentation.state.WeatherListUiState
import compose_multiplatfrom_weather_app.composeapp.generated.resources.Res
import compose_multiplatfrom_weather_app.composeapp.generated.resources.last_updated_hours_value
import compose_multiplatfrom_weather_app.composeapp.generated.resources.last_updated_on
import compose_multiplatfrom_weather_app.composeapp.generated.resources.last_updated_minutes_value
import compose_multiplatfrom_weather_app.composeapp.generated.resources.not_available_text
import compose_multiplatfrom_weather_app.composeapp.generated.resources.last_updated_seconds_value
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.jetbrains.compose.resources.getString
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

class WeatherListViewModel(
    private val weatherListUseCase: WeatherListUseCase,
    private val ioDispatcher: CoroutineDispatcher = Dispatchers.IO
) : ViewModel() {
    private val TAG = "WeatherListViewModel"
    private val _weatherListUiState : MutableStateFlow<List<WeatherListUiState>> = MutableStateFlow(emptyList())
    val weatherListUiState : StateFlow<List<WeatherListUiState>> = _weatherListUiState.asStateFlow()

    private val _searchPlaceUiState : MutableStateFlow<SearchUiState> = MutableStateFlow(
        SearchUiState()
    )
    val searchPlaceUiState : StateFlow<SearchUiState> = _searchPlaceUiState.asStateFlow()

    private val _weatherListScreenUiState : MutableStateFlow<WeatherListScreenState> = MutableStateFlow(
        WeatherListScreenState()
    )
    val weatherListScreenUiState : StateFlow<WeatherListScreenState> = _weatherListScreenUiState.asStateFlow()

    fun getWeatherList(){
        viewModelScope.launch(ioDispatcher) {
            fetchWeatherList().let {
                val newWeatherListUiStateList = mutableListOf<WeatherListUiState>()
                newWeatherListUiStateList.addAll(it)
                withContext(Dispatchers.Main) {
                    _weatherListUiState.value = newWeatherListUiStateList.toList()
                }
            }
           /* weatherListUseCase.getWeatherList().let { weatherList ->
                weatherList.map { weather ->
                    WeatherListUiState(
                        place = weather.place,
                        location = weather.cityName,
                        description = weather.description,
                        temperature = weather.tempInC.toString(),
                        windSpeed = weather.windSpeedInKmph.toString(),
                        lastUpdatedValue = getLastUpdatedValue(weather.lastUpdatedTimeMillsUTC)
                    )
                }.let {
                    val newWeatherListUiStateList = mutableListOf<WeatherListUiState>()
                    newWeatherListUiStateList.addAll(it)
                    withContext(Dispatchers.Main) {
                        _weatherListUiState.value = newWeatherListUiStateList.toList()
                    }
                }
            }*/
        }
    }

    private suspend fun fetchWeatherList() : List<WeatherListUiState> {
        return weatherListUseCase.getWeatherList().let { weatherList ->
            weatherList.map { weather ->
                WeatherListUiState(
                    place = weather.place,
                    location = weather.cityName,
                    description = weather.description,
                    temperature = weather.tempInC.toString(),
                    windSpeed = weather.windSpeedInKmph.toString(),
                    lastUpdatedValue = getLastUpdatedValue(weather.lastUpdatedTimeMillsUTC)
                )
            }
        }
    }

    fun onSearchPlaceQueryChanged(searchQuery : String) {
        _searchPlaceUiState.value = _searchPlaceUiState.value.copy(searchQuery = searchQuery)
        var searchJob : Job? = null
        if(searchQuery.length > 3){
            searchJob?.cancel()
            searchJob = viewModelScope.launch {
                delay(500)
                _searchPlaceUiState.value = _searchPlaceUiState.value.copy(isSearchProgress = true)
                weatherListUseCase.getPlaceSuggestions(searchQuery).let { placeSuggestions ->
                    _searchPlaceUiState.value = _searchPlaceUiState.value.copy(placeSuggestions = placeSuggestions, isSearchProgress = false, isShowSearchSuggestions = true)
                }
            }
        }
        if(searchQuery.isEmpty()){
            _searchPlaceUiState.value = _searchPlaceUiState.value.copy(isShowSearchSuggestions = false)
        }
    }

    fun onSearchPlaceClicked(place : String) {

    }

    fun showFilterOptions(show : Boolean) {
        _weatherListScreenUiState.value = _weatherListScreenUiState.value.copy(showFiltersBottomSheet = show)
    }

    fun onFilterOptionSelected(places : List<Place>) {
        viewModelScope.launch {
            val allPlaces = fetchWeatherList()
            val filteredPalces : MutableList<WeatherListUiState> = allPlaces.filter { p1 -> places.find { p2 -> p2.country == p1.place.country } != null }.toMutableList()
            places.find { it.country == Country.Others.name }.let {
                allPlaces.filter { it.place.country != Country.USA.name &&  it.place.country != Country.India.name}.let {
                    filteredPalces.addAll(it)
                }
            }
            withContext(Dispatchers.Main){
                _weatherListUiState.value = filteredPalces.toMutableList()
            }
        }
    }

    @OptIn(ExperimentalTime::class)
    private suspend fun getLastUpdatedValue(timestampUTC: Long) : String {
        if(timestampUTC > 0) {
            val now = Clock.System.now().toEpochMilliseconds()
            val diff = (now - timestampUTC) / 1000
            return when {
                diff < 60 -> getString(Res.string.last_updated_seconds_value, diff.toString())
                diff < 3600 -> getString(Res.string.last_updated_minutes_value, (diff / 60).toString())
                diff < 86400 -> getString(Res.string.last_updated_hours_value, (diff / 3600).toString())
                else -> getString(Res.string.last_updated_on, DateUtil.formatDate(timestampUTC, DateUtil.getMMDDYYDateFormat()))
            }
        }else {
            return getString(Res.string.not_available_text)
        }
    }
}