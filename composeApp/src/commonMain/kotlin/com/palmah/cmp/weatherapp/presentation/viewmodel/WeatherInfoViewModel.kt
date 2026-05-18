package com.palmah.composeweatherapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.touchlab.kermit.Logger
import com.palmah.composeweatherapp.domain.model.Place
import com.palmah.composeweatherapp.domain.model.Weather
import com.palmah.composeweatherapp.domain.repository.IPlacesRepo
import com.palmah.composeweatherapp.domain.usecase.WeatherInfoUseCase
import com.palmah.composeweatherapp.presentation.state.WeatherInfoUiState
import compose_multiplatfrom_weather_app.composeapp.generated.resources.Res
import compose_multiplatfrom_weather_app.composeapp.generated.resources.humidity_value
import compose_multiplatfrom_weather_app.composeapp.generated.resources.not_available
import compose_multiplatfrom_weather_app.composeapp.generated.resources.pressure_value
import compose_multiplatfrom_weather_app.composeapp.generated.resources.temp_value
import compose_multiplatfrom_weather_app.composeapp.generated.resources.visibility_value
import compose_multiplatfrom_weather_app.composeapp.generated.resources.wind_speed_value
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.getString
import org.jetbrains.compose.resources.stringResource

class WeatherInfoViewModel(
    private val weatherInfoUseCase: WeatherInfoUseCase,
    private val cityRepo: IPlacesRepo,
    private val ioDispatcher: CoroutineDispatcher = Dispatchers.IO
) : ViewModel() {
    private val TAG = "WeatherInfoViewModel"
    private val _weatherInfoUiSate: MutableStateFlow<WeatherInfoUiState> =
        MutableStateFlow(WeatherInfoUiState())
    val weatherInfoUiState: StateFlow<WeatherInfoUiState> = _weatherInfoUiSate

    init {
        //getWeatherInfo()
    }

    fun getWeatherInfo(place: Place) {
        viewModelScope.launch(ioDispatcher) {
            /*weatherInfoUseCase.getWeatherInfo(place)?.let { weatherInfo ->
                Logger.d(
                    tag = TAG,
                    throwable = null,
                    messageString = "Weather in ${place.city}: $weatherInfo"
                )
                processWeatherInfo(weatherInfo)
            }*/

            _weatherInfoUiSate.value = _weatherInfoUiSate.value.copy(isLoading = true)
            weatherInfoUseCase.getWeatherResult(place).let { weatherInfo ->
                if(weatherInfo.isSuccess){
                    Logger.d(
                        tag = TAG,
                        throwable = null,
                        messageString = "Weather in ${place.city}: $weatherInfo"
                    )
                    processWeatherInfo(weatherInfo.getOrDefault(Weather()))
                }else{
                    processErrorWeatherInfo(place, weatherInfo.exceptionOrNull())
                }
            }
        }
    }

    private suspend fun processWeatherInfo(weatherInfo : Weather) {
        _weatherInfoUiSate.update {
            it.copy(
                cityName = weatherInfo.cityName,
                description = weatherInfo.description,
                temperature = getString(Res.string.temp_value, weatherInfo.tempInC.toString()),
                windSpeed = getString(Res.string.wind_speed_value, weatherInfo.windSpeedInKmph.toString()),
                humidity = getString(Res.string.humidity_value, weatherInfo.humidity.toString()),
                pressure = getString(Res.string.pressure_value, weatherInfo.pressureInHpa.toString()),
                visibility = getString(Res.string.visibility_value, weatherInfo.visibilityInKm.toString()),
                location = weatherInfo.location,
                isLoading = false
            )
        }
    }

    private suspend fun processErrorWeatherInfo(place: Place, error : Throwable?) {
        val notAvailable = getString(Res.string.not_available)
        _weatherInfoUiSate.update {
            it.copy(
                cityName = place.city,
                description = notAvailable,
                temperature = notAvailable,
                windSpeed = notAvailable,
                humidity = notAvailable,
                pressure = notAvailable,
                visibility = notAvailable,
                location = place.city,
                isLoading = false
            )
        }
    }
}