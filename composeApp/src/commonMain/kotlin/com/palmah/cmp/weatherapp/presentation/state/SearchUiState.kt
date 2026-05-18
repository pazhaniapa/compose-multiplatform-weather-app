package com.palmah.composeweatherapp.presentation.state

import com.palmah.composeweatherapp.domain.model.Place

data class SearchUiState(
    val searchQuery: String = "",
    val isSearchProgress: Boolean = false,
    val isShowSearchSuggestions: Boolean = false,
    val placeSuggestions: List<Place> = emptyList()
)
