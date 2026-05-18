package com.palmah.composeweatherapp.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class CityDto(
    val name: String,
    val latitude: Double,
    val longitude: Double,
    val country: String,
    val population: Long,
    val region: String,
    val is_capital: Boolean
)