package com.palmah.composeweatherapp.domain.repository

import com.palmah.composeweatherapp.domain.model.Place

interface IPlacesRepo {
    suspend fun getPlaceSuggestions(cityName : String) : List<Place>
}