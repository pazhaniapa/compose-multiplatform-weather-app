package com.palmah.composeweatherapp.data.remote

import com.palmah.composeweatherapp.common.CITY_API_KEY
import com.palmah.composeweatherapp.data.remote.dto.CityDto
import com.palmah.composeweatherapp.data.remote.dto.PlacesSuggestionRequest
import com.palmah.composeweatherapp.data.remote.dto.PlacesSuggestionDto
import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.Headers
import de.jensklingenberg.ktorfit.http.POST
import de.jensklingenberg.ktorfit.http.Query

interface PlacesApi {
    @GET("v1/city")
    @Headers("X-Api-Key: $CITY_API_KEY")
    suspend fun getCites(@Query ("name") city : String) : List<CityDto>

    @POST("places:autocomplete")
    suspend fun getPlacesSuggestions(@Body request : PlacesSuggestionRequest) : PlacesSuggestionDto
}