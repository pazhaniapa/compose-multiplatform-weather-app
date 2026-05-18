package com.palmah.composeweatherapp.presentation.state

import com.palmah.composeweatherapp.domain.model.WeatherDataSource

data class SettingsUiState(val settingsList : List<WeatherDataSource>)
