package com.palmah.composeweatherapp.presentation.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BlurOn
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.Filter
import androidx.compose.material.icons.filled.Filter2
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Grain
import androidx.compose.material.icons.filled.NightsStay
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.WbCloudy
import androidx.compose.material.icons.filled.WbIridescent
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.rememberNavController
import com.palmah.composeweatherapp.domain.model.Place
import com.palmah.composeweatherapp.presentation.state.WeatherListUiState
import com.palmah.composeweatherapp.presentation.viewmodel.WeatherListViewModel
import org.koin.mp.KoinPlatform

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherListScreen(onWeatherListItemClicked: (place: Place) -> Unit) {
    val navController = rememberNavController()
    val weatherListViewModel: WeatherListViewModel = remember { KoinPlatform.getKoin().get() }
    val weatherListState = weatherListViewModel.weatherListUiState.collectAsState()
    val searchPlaceUiState = weatherListViewModel.searchPlaceUiState.collectAsState()
    val weatherListScreenUiState = weatherListViewModel.weatherListScreenUiState.collectAsState()

    LaunchedEffect(Unit) {
        weatherListViewModel.getWeatherList()
    }

    Scaffold(floatingActionButton = {
        FloatingActionButton(onClick = {
            weatherListViewModel.showFilterOptions(true)
        }, containerColor = Color.White, contentColor = Color.Black, modifier = Modifier) {
            Icon(imageVector = Icons.Filled.FilterList, contentDescription = "Filter")
        }
    }, floatingActionButtonPosition = FabPosition.End) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Top
        ) {
            PlacesSearchBar(
                searchQuery = searchPlaceUiState.value.searchQuery,
                isSearchProgress = searchPlaceUiState.value.isSearchProgress,
                isShowSearchSuggestions = searchPlaceUiState.value.isShowSearchSuggestions,
                onSearchQueryChanged = {
                    weatherListViewModel.onSearchPlaceQueryChanged(it)
                },
                placeSuggestions = searchPlaceUiState.value.placeSuggestions,
                onWeatherItemClicked = onWeatherListItemClicked
            )
            Spacer(modifier = Modifier.padding(3.dp))
            LazyColumn(modifier = Modifier.fillMaxSize().padding(6.dp)) {
                items(items = weatherListState.value) {
                    WeatherListItem(it) { place ->
                        onWeatherListItemClicked(place)
                    }
                }
            }
        }

    }

    if (weatherListScreenUiState.value.showFiltersBottomSheet) {
        WeatherFilterBottomSheet(
            onDismiss = { weatherListViewModel.showFilterOptions(false) },
            onApplyFilter = { filter ->
                // Handle filter application
                println("Filter applied: $filter")
                weatherListViewModel.onFilterOptionSelected(filter)
            }
        )
    }
}


@Composable
fun WeatherListItem(weather: WeatherListUiState, onWeatherItemClicked: (place : Place) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp).clickable {
                onWeatherItemClicked(weather.place)
            }, // Padding around each card
        shape = RoundedCornerShape(16.dp), // Rounded corners for the card
        colors = CardDefaults.cardColors(
            containerColor = Color.White // White background for each item card
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp) // Subtle shadow
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp, horizontal = 16.dp).clickable {
                    onWeatherItemClicked(weather.place)
                },
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween // Distribute content
        ) {
            // Left Section: Icon, Location Name, Last Updated
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f) // Allows text to take available space
            ) {
                // Weather Icon
                WeatherIconForListItem(description = weather.description)
                Spacer(Modifier.width(12.dp))

                Column {
                    Text(
                        text = weather.place.city + ", " + weather.place.country,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = DarkText,
                        maxLines = 1
                    )
                    Text(
                        text = weather.description,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.Gray,
                        maxLines = 1
                    )
                    Text(
                        text = weather.lastUpdatedValue,
                        fontSize = 12.sp,
                        color = Color.Gray,
                        maxLines = 1
                    )
                }
            }

            // Right Section: Temperature
            Text(
                text = "${weather.temperature}°C",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = DarkText,
                modifier = Modifier.padding(start = 8.dp) // Spacing from left content
            )
        }
    }
}

/**
 * Helper Composable to choose an appropriate icon based on weather description.
 * You would expand this with more detailed logic and custom SVGs in a real app.
 */
@Composable
fun WeatherIconForListItem(description: String) {
    val (icon, tint) = getWeatherIcon(description)

    Icon(
        imageVector = icon,
        contentDescription = "$description weather icon",
        modifier = Modifier.size(36.dp),
        tint = tint
    )
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlacesSearchBar(
    searchQuery: String,
    isSearchProgress: Boolean,
    isShowSearchSuggestions: Boolean,
    onSearchQueryChanged: (String) -> Unit,
    placeSuggestions: List<Place>,
    onWeatherItemClicked: (place: Place) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.Top) {
        SearchBar(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp,6.dp,12.dp,6.dp),
            windowInsets = WindowInsets(0,0,0,0),
            expanded = isShowSearchSuggestions,
            onExpandedChange = { expanded = it },
            inputField = {
                SearchBarDefaults.InputField(
                    query = searchQuery,
                    onQueryChange = {
                        onSearchQueryChanged(it)
                    },
                    onSearch = {
                        //expanded = true
                        onSearchQueryChanged(it)
                    },
                    expanded = isShowSearchSuggestions,
                    onExpandedChange = { expanded = !it },
                    placeholder = { Text("Search city") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Filled.Search,
                            contentDescription = null,
                            tint = Color.Gray
                        )
                    },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { onSearchQueryChanged("") }) {
                                Icon(Icons.Filled.Close, contentDescription = "Clear")
                            }
                        }
                    }
                )
            },
            content = {
                // Suggestion list when expanded
                LazyColumn {
                    items(placeSuggestions) { item ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    //searchQuery = item.city
                                    expanded = false
                                    onWeatherItemClicked(item)
                                }
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(item.city, fontWeight = FontWeight.SemiBold)
                            Spacer(Modifier.width(8.dp))
                            Text(item.country, color = Color.Gray, fontSize = 12.sp)
                        }
                    }
                }
            }
        )
    }
}

