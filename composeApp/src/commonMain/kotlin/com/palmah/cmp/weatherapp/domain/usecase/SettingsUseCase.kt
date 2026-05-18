package com.palmah.composeweatherapp.domain.usecase

import com.palmah.composeweatherapp.common.APP_SETTINGS_WEATHER_DATA_SOURCES_KEY
import com.palmah.composeweatherapp.domain.model.WeatherDataSource
import com.russhwolf.settings.Settings

class SettingsUseCase {
    private val settings : Settings = Settings()

    suspend fun setWeatherDataSource(source : String) {
        settings.putString(APP_SETTINGS_WEATHER_DATA_SOURCES_KEY, source)
    }

    fun getWeatherDataSource() : String {
        return settings.getString(APP_SETTINGS_WEATHER_DATA_SOURCES_KEY, WeatherDataSource.WeatherApi.name)
    }
}