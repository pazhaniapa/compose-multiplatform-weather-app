package com.palmah.composeweatherapp.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class PlacesSuggestionRequest(
    val input: String,
    val includedPrimaryTypes: List<String>
)
