package com.palmah.composeweatherapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.palmah.composeweatherapp.common.APP_SETTINGS_WEATHER_DATA_SOURCES_KEY
import com.palmah.composeweatherapp.domain.model.Setting
import com.palmah.composeweatherapp.domain.model.WeatherDataSource
import com.palmah.composeweatherapp.domain.usecase.SettingsUseCase
import com.russhwolf.settings.Settings
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SettingsViewModel(
    private val ioDispatcher: CoroutineDispatcher = Dispatchers.IO,
    private val settingsUseCase: SettingsUseCase
) : ViewModel() {
    private val appSettings: Settings = Settings()
    private val settingList: List<Setting> = listOf(
        Setting(name = WeatherDataSource.WeatherApi.displayName, isSelected = true),
        Setting(name = WeatherDataSource.OpenWeatherMap.displayName, isSelected = false)
    )

    private val _settingsUiState: MutableStateFlow<List<Setting>> =
        MutableStateFlow<List<Setting>>(settingList)
    val settingsUiState: StateFlow<List<Setting>> = _settingsUiState.asStateFlow()

    init {
        val selectedDataSource = appSettings.getString(
            APP_SETTINGS_WEATHER_DATA_SOURCES_KEY,
            WeatherDataSource.WeatherApi.name
        )
        onSettingsItemSelected(
            Setting(
                name = getSettingDisplayName(selectedDataSource),
                isSelected = true
            ), true
        )
    }

    fun onSettingsItemSelected(setting: Setting, isSelected: Boolean) {
        val updatedSettingsList = _settingsUiState.value.map {
            if (it.name == setting.name) {
                it.copy(isSelected = isSelected)
            } else {
                it.copy(isSelected = false)
            }
        }

        _settingsUiState.value = updatedSettingsList.toMutableList()
    }

    fun onSaveClicked() {
        _settingsUiState.value.find { it.isSelected }?.let { selectedDataSource ->
            when (selectedDataSource.name) {
                WeatherDataSource.WeatherApi.displayName -> WeatherDataSource.WeatherApi
                WeatherDataSource.OpenWeatherMap.displayName -> WeatherDataSource.OpenWeatherMap
                else -> WeatherDataSource.WeatherApi
            }
            viewModelScope.launch(ioDispatcher) {
                settingsUseCase.setWeatherDataSource(selectedDataSource.name)
            }
        }
    }

    private fun getSettingDisplayName(sourceName: String): String {
        return when (sourceName) {
            WeatherDataSource.WeatherApi.name -> WeatherDataSource.WeatherApi.displayName
            WeatherDataSource.OpenWeatherMap.name -> WeatherDataSource.OpenWeatherMap.displayName
            else -> ""
        }
    }
}