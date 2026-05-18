package com.palmah.composeweatherapp.common.utils

import kotlin.math.round

object UnitsConversionHelper {
    fun kelvinToCelsius(kelvin: Double): Double {
        return  round ((kelvin - 273.15) * 100) / 100.0
    }

    fun msToKmh(ms: Double): Double {
        return round((ms * 3.6) * 100) / 100.0
    }

    fun metersToKilometers(meters: Int): Double {
        return meters / 1000.0
    }

    fun milliBarsToHpa(millibars: Double): Double {
        return millibars * 1.0
    }
}