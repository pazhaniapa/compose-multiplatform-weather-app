package com.palmah.composeweatherapp.data.repository

import co.touchlab.kermit.Logger
import com.palmah.composeweatherapp.data.remote.PlacesApiClient
import com.palmah.composeweatherapp.data.remote.dto.CityDto
import com.palmah.composeweatherapp.data.remote.dto.PlacesSuggestionDto
import com.palmah.composeweatherapp.data.remote.dto.PlacesSuggestionRequest
import com.palmah.composeweatherapp.data.remote.dto.toPlacesList
import com.palmah.composeweatherapp.domain.model.Place
import com.palmah.composeweatherapp.domain.repository.IPlacesRepo

class PlacesRepoImpl : IPlacesRepo {
    val TAG = "PlacesRepoImpl"

    override suspend fun getPlaceSuggestions(cityName: String): List<Place> {
        val placesApi = PlacesApiClient.placesApiApiService
        try {
            Logger.d(
                tag = TAG,
                throwable = null,
                messageString = "Fetching city Info for city: $cityName"
            )
            val placesSuggestionRequest = PlacesSuggestionRequest(
                input = cityName,
                includedPrimaryTypes = listOf("(cities)")
            )
            return placesApi.getPlacesSuggestions(placesSuggestionRequest).toPlacesList()
        } catch (e: Exception) {
            Logger.d(
                tag = TAG,
                throwable = e,
                messageString = "Error fetching cities for name: $cityName - ${e.message}"
            )
        }
        return listOf()
    }
}