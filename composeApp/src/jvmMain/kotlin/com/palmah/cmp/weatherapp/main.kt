package com.palmah.cmp.weatherapp

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.palmah.composeweatherapp.di.appModule
import org.koin.core.context.startKoin
import org.koin.dsl.module

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "ComposeWeatherApp",
    ) {
        startKoin {
            modules(appModule)
        }
        App()

    }
}