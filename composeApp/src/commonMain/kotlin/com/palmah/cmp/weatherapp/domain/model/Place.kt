package com.palmah.composeweatherapp.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Place(val city : String = "", val country : String = "")