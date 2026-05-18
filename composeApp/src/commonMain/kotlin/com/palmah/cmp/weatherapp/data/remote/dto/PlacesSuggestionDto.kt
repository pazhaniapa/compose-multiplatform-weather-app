package com.palmah.composeweatherapp.data.remote.dto

import com.palmah.composeweatherapp.domain.model.Place
import kotlinx.serialization.Serializable

@Serializable
data class PlacesSuggestionDto(
    val suggestions: List<Suggestion>? = null
)

@Serializable
data class Suggestion(
    val placePrediction: PlacePrediction? = null
)

@Serializable
data class PlacePrediction(
    val place: String? = null,
    val placeId: String? = null,
    val text: PredictionText? = null,
    val structuredFormat: StructuredFormat? = null,
    val types: List<String>? = null
)

@Serializable
data class PredictionText(
    val text: String? = null,
    val matches: List<Match>? = null
)

@Serializable
data class StructuredFormat(
    val mainText: MainText? = null,
    val secondaryText: SecondaryText? = null
)

@Serializable
data class MainText(
    val text: String? = null,
    val matches: List<Match>? = null
)

@Serializable
data class SecondaryText(
    val text: String? = null
)

@Serializable
data class Match(
    val endOffset: Int? = null
)

fun PlacesSuggestionDto.toPlacesList() : List<Place> {
    return this.suggestions?.mapNotNull { suggestion ->
        val city = suggestion.placePrediction?.structuredFormat?.mainText?.text
        val secondaryText = suggestion.placePrediction?.structuredFormat?.secondaryText?.text
        val country = secondaryText?.substringAfterLast(", ")?.trim()
        if (city != null && country != null) {
            Place(city = city, country = country)
        } else {
            null
        }
    } ?: emptyList()
}
