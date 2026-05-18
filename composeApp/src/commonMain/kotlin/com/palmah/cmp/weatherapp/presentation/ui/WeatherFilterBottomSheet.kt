package com.palmah.composeweatherapp.presentation.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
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
import com.palmah.composeweatherapp.domain.model.Country
import com.palmah.composeweatherapp.domain.model.Place
import com.palmah.composeweatherapp.presentation.ui.composables.PrimaryActionButton
import com.palmah.composeweatherapp.presentation.ui.composables.SecondaryActionButton
import com.palmah.composeweatherapp.presentation.viewmodel.WeatherFilterViewModel
import compose_multiplatfrom_weather_app.composeapp.generated.resources.Res
import compose_multiplatfrom_weather_app.composeapp.generated.resources.apply_filters
import compose_multiplatfrom_weather_app.composeapp.generated.resources.cancel
import compose_multiplatfrom_weather_app.composeapp.generated.resources.save
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import org.koin.mp.KoinPlatform

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherFilterBottomSheet(
    onDismiss: () -> Unit,
    onApplyFilter: (List<Place>) -> Unit
){
    val weatherFilterViewModel : WeatherFilterViewModel = remember { KoinPlatform.getKoin().get() }
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val weatherFilterUiState = weatherFilterViewModel.weatherFilterUiState.collectAsState()
    //var selectedFilters by remember { mutableStateOf(mutableListOf(Place(country = Country.India.name))) }


    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = Color.White,
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Text(
                text = "Filters",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            weatherFilterUiState.value.places.forEach { filter ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            weatherFilterViewModel.onPlaceSelected(filter, !weatherFilterUiState.value.selectedPlaces.contains(filter))
                        }
                        .padding(vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = filter.country, fontSize = 16.sp)

                    //Spacer(modifier = Modifier.width(8.dp))

                    Checkbox( checked = weatherFilterUiState.value.selectedPlaces.contains(filter),
                        onCheckedChange = { isChecked ->
                            weatherFilterViewModel.onPlaceSelected(filter, isChecked)
                        })
                }
            }

            Spacer(modifier = Modifier.padding(8.dp))

            Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Bottom) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    SecondaryActionButton(text = stringResource(Res.string.cancel), onClick = {
                        onDismiss()
                    }, modifier = Modifier.weight(0.4f), enabled = true)

                    Spacer(modifier = Modifier.weight(0.2f))

                    PrimaryActionButton(onClick = {
                        onApplyFilter(weatherFilterUiState.value.selectedPlaces)
                        onDismiss()
                    }, text = stringResource(Res.string.apply_filters), modifier = Modifier.weight(0.4f))
                }
            }

        }
    }
}