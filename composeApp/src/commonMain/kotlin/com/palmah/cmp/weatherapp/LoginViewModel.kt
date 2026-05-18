package com.palmah.cmp.weatherapp

import androidx.lifecycle.ViewModel
import co.touchlab.kermit.Logger

class LoginViewModel : ViewModel() {
    val greetingMessage = "Welcome to the Weather App! Please log in to continue."
    init {
        Logger.d(tag = "LoginViewModel", messageString = "LoginViewModel initialized")
    }
}