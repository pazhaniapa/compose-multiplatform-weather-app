package com.palmah.composeweatherapp.presentation.ui

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BlurOn
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.Grain
import androidx.compose.material.icons.filled.NightsStay
import androidx.compose.material.icons.filled.WbCloudy
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

/**
 * Helper Composable to choose an appropriate icon based on weather description.
 * You would expand this with more detailed logic and custom SVGs in a real app.
 */
fun getWeatherIcon(description: String) : Pair<ImageVector, Color> {
    return when {
        description.contains("Sunny", ignoreCase = true) -> Icons.Filled.WbSunny to Color.Yellow
        description.contains("Clear", ignoreCase = true) -> Icons.Filled.WbSunny to Color.Yellow
        description.contains("Cloudy", ignoreCase = true) -> Icons.Filled.WbCloudy to Color.Gray
        description.contains("Overcast", ignoreCase = true) -> Icons.Filled.WbCloudy to Color.Gray
        description.contains("Rain", ignoreCase = true) -> Icons.Filled.Grain to Color.Blue
        description.contains("Night", ignoreCase = true) -> Icons.Filled.NightsStay to Color.Blue
        description.contains("Mist", ignoreCase = true) -> Icons.Filled.BlurOn to Color.Blue
        description.contains("Fog", ignoreCase = true) -> Icons.Filled.BlurOn to Color.Blue
        // Add more conditions as needed
        else -> Icons.Filled.Cloud to Color.Gray // Default
    }

    /*Icon(
        imageVector = icon,
        contentDescription = "$description weather icon",
        modifier = Modifier.size(36.dp),
        tint = tint
    )*/
}