package com.palmah.composeweatherapp.presentation.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.touchlab.kermit.Logger
import com.palmah.composeweatherapp.domain.model.MenuItems
import com.palmah.composeweatherapp.presentation.navigation.WeatherInfoScreenRoute
import com.palmah.composeweatherapp.presentation.navigation.WeatherListScreenRoute
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DrawerListItem(menuItem : MenuItems, modifier: Modifier) {
    Column(modifier = Modifier.fillMaxSize()) {
        Row(modifier = modifier.fillMaxWidth().padding(8.dp)) {
            Icon(
                imageVector = getMenuIcon(menuItem),
                tint = Color.Black,
                contentDescription = menuItem.name,
            )

            Spacer(modifier = Modifier.padding(4.dp))

            Text(text = menuItem.name, fontSize = 16.sp, fontWeight = FontWeight.Medium, color = Color.Black)
        }
        Spacer(modifier = Modifier.padding(4.dp))
        HorizontalDivider(thickness = 1.dp, color = Color.LightGray)
        Spacer(modifier = Modifier.padding(4.dp))
    }

}

fun getMenuIcon(menuItem: MenuItems) : ImageVector {
    return when (menuItem) {
        MenuItems.HOME -> Icons.Filled.Home
        MenuItems.PLACES -> Icons.Filled.Place
        MenuItems.SETTINGS -> Icons.Filled.Settings
        else -> Icons.Filled.Home
    }
}