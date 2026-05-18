package com.palmah.composeweatherapp.data.remote

import com.palmah.composeweatherapp.common.PLACES_API_BASE_URL
import de.jensklingenberg.ktorfit.Ktorfit

object PlacesApiClient {
    private val ktorFit = Ktorfit.Builder().baseUrl(PLACES_API_BASE_URL).httpClient(httpClient()).build()

    val placesApiApiService = ktorFit.createPlacesApi()
}