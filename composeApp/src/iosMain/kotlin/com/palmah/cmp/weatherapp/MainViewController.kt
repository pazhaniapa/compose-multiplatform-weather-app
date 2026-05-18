package com.palmah.cmp.weatherapp

import androidx.compose.ui.window.ComposeUIViewController
import com.palmah.composeweatherapp.di.appModule
import org.koin.core.context.startKoin

fun MainViewController() = ComposeUIViewController {
    startKoin{
        modules(appModule)
    }
    App()
}