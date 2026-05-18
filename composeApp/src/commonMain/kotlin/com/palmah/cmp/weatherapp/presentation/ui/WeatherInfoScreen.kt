package com.palmah.composeweatherapp.presentation.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.Backup
import androidx.compose.material.icons.filled.Dehaze
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Thermostat
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.WbAuto
import androidx.compose.material.icons.filled.WbCloudy
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.palmah.composeweatherapp.domain.model.Place
import com.palmah.composeweatherapp.presentation.state.WeatherInfoUiState
import com.palmah.composeweatherapp.presentation.viewmodel.WeatherInfoViewModel
import com.palmah.learn2.AppColors
import com.palmah.learn2.localAppColors
import compose_multiplatfrom_weather_app.composeapp.generated.resources.Res
import compose_multiplatfrom_weather_app.composeapp.generated.resources.weather_info
import org.jetbrains.compose.resources.stringResource
import org.koin.mp.KoinPlatform

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherInfoScreen(navController: NavController, place: Place) {
    val weatherInfoViewModel : WeatherInfoViewModel = remember { KoinPlatform.getKoin().get() }
    val weatherInfoUiState = weatherInfoViewModel.weatherInfoUiState.collectAsState()

    LaunchedEffect(Unit) {
        if(place.city.isNotEmpty()){
            weatherInfoViewModel.getWeatherInfo(place)
        }else{
            weatherInfoViewModel.getWeatherInfo(Place("Tiruvannamalai", "India"))
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                modifier = Modifier.fillMaxWidth(),
                title = { Text(text = stringResource(Res.string.weather_info)) },
                colors = TopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    scrolledContainerColor = MaterialTheme.colorScheme.primaryContainer,
                    navigationIconContentColor = Color.White,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    actionIconContentColor = Color.White
                ),
                navigationIcon = { IconButton(onClick = {
                    navController.popBackStack()
                }) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = MaterialTheme.colorScheme.onPrimary
                    )
                } })
        }) { paddingValues ->
        Column(modifier = Modifier.fillMaxSize().padding(paddingValues), verticalArrangement = Arrangement.Center) {
            Box(modifier = Modifier.fillMaxSize()) {
                if (weatherInfoUiState.value.isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center),
                        color = MaterialTheme.colorScheme.primary
                    )
                } else {
                    WeatherInfoCard(weather = weatherInfoUiState.value)
                }
            }
        }
    }


}

@Composable
fun WeatherInfoCard(weather: WeatherInfoUiState) {
    // Outer background color (light grey from mockup background)
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFEFEFEF)).padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        // Main Container Card
        Column(
            modifier = Modifier
                .fillMaxSize().padding(2.dp)
                .clip(RoundedCornerShape(32.dp))
                .background(LightCardBackground)
        ) {
            // --- 1. Header Section (Rounded Blue Top) ---
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .clip(RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp))
                    .background(SkyBlue)
                    .padding(top = 24.dp),
                contentAlignment = Alignment.TopCenter
            ) {
                Text(
                    modifier = Modifier.align(Alignment.Center),
                    text = weather.location,
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            // --- 2. Main Weather Content ---
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(Modifier.height(8.dp))

                // Weather Icon (Sun with Thermometer)
                val (icon, tint) = getWeatherIcon(weather.description)
                Icon(
                    imageVector = icon,
                    contentDescription = "Weather Icon",
                    modifier = Modifier.size(72.dp),
                    tint = tint
                )

                Spacer(Modifier.height(8.dp))

                // Temperature
                Text(
                    text = weather.temperature,
                    fontSize = 64.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkText
                )

                // Description
                Text(
                    text = weather.description,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Medium,
                    color = DarkText
                )

                Spacer(Modifier.height(4.dp))

                // Location (Smaller)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Filled.LocationOn,
                        contentDescription = "Location Icon",
                        modifier = Modifier.size(16.dp),
                        tint = DetailIconColor
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = weather.location.split(",").first(),
                        fontSize = 14.sp,
                        color = Color.Gray
                    )
                }

                Spacer(Modifier.height(40.dp))

                // --- 3. Details Grid ---
                WeatherDetailsGrid(weather)

                Spacer(Modifier.height(24.dp))
            }
        }
    }
}

@Composable
fun WeatherDetailsGrid(weather: WeatherInfoUiState) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White)
            .padding(vertical = 16.dp, horizontal = 12.dp)
    ) {
        // Row 1: Humidity and Wind Speed
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            WeatherDetailItem(
                icon = Icons.Filled.WaterDrop,
                label = "Humidity",
                value = "${weather.humidity}",
                iconRotation = 0f
            )
            WeatherDetailItem(
                // Use ArrowForward as a placeholder for the wind icon (Swirl)
                icon = Icons.AutoMirrored.Filled.ArrowForward,
                label = "Wind Speed",
                value = weather.windSpeed,
                iconRotation = 45f // Rotate to simulate a swirl or wind direction
            )
        }

        // Horizontal Divider Line
        HorizontalDivider(
            modifier = Modifier.padding(vertical = 16.dp, horizontal = 12.dp),
            color = Color(0xFFF0F0F0),
            thickness = 1.dp
        )

        // Row 2: Pressure and Visibility
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            WeatherDetailItem(
                // Thermostat for pressure, representing air heat/state
                icon = Icons.Filled.Thermostat,
                label = "Pressure",
                value = weather.pressure,
                iconRotation = 0f
            )
            WeatherDetailItem(
                icon = Icons.Filled.Visibility,
                label = "Visibility",
                value = weather.visibility,
                iconRotation = 0f
            )
        }
    }
}

@Composable
fun RowScope.WeatherDetailItem(
    icon: ImageVector,
    label: String,
    value: String,
    iconRotation: Float
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .weight(1f)
            .padding(vertical = 4.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                modifier = Modifier
                    .size(24.dp)
                    .padding(end = 4.dp),
                tint = DetailIconColor
            )
            Text(
                text = value,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = DarkText
            )
        }
        Spacer(Modifier.height(4.dp))
        Text(
            text = label,
            fontSize = 14.sp,
            color = Color.Gray
        )
    }
}

// --- Custom Colors based on the Mockup ---
private val SkyBlue = Color(0xFF8AC7EE)
private val LightCardBackground = Color(0xFFF7F7F7)
 val DarkText = Color(0xFF282828) //TODO move to common place
private val DetailIconColor = Color(0xFF4C8AAB)
private val SunYellow = Color(0xFFFFC107)
