package com.palmah.cmp.weatherapp

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import co.touchlab.kermit.Logger
import com.palmah.composeweatherapp.domain.model.MenuItems
import com.palmah.composeweatherapp.domain.model.Place
import com.palmah.composeweatherapp.presentation.navigation.SettingsScreenRoute
import com.palmah.composeweatherapp.presentation.navigation.WeatherInfoScreenRoute
import com.palmah.composeweatherapp.presentation.navigation.WeatherListScreenRoute
import com.palmah.composeweatherapp.presentation.ui.DrawerListItem
import com.palmah.composeweatherapp.presentation.ui.SettingsScreen
import com.palmah.composeweatherapp.presentation.ui.WeatherInfoScreen
import com.palmah.composeweatherapp.presentation.ui.WeatherListScreen
import com.palmah.learn2.MyAppTheme
import compose_multiplatfrom_weather_app.composeapp.generated.resources.Res
import compose_multiplatfrom_weather_app.composeapp.generated.resources.app_name
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.stringResource


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun App() {
    val navController = rememberNavController()
    val drawerItems = MenuItems.entries.toList()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val navBackStackEntry = navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry.value?.destination?.route
    val isPrimaryScreenState = remember(currentRoute) {
        mutableStateOf(
            !currentRoute.orEmpty()
                .startsWith(WeatherInfoScreenRoute::class.qualifiedName.orEmpty())
        )
    }

    MyAppTheme {
        ModalNavigationDrawer(drawerContent = {
            ModalDrawerSheet(modifier = Modifier.fillMaxSize().padding(0.dp, 0.dp, 32.dp, 0.dp)) {
                Text(
                    text = stringResource(Res.string.app_name),
                    style = MaterialTheme.typography.headlineSmall,
                    fontSize = 20.sp,
                    modifier = Modifier.padding(16.dp)
                )
                LazyColumn(modifier = Modifier.padding(8.dp)) {
                    items(drawerItems) { menuItem ->
                        DrawerListItem(menuItem, modifier = Modifier.clickable {
                            println("Side Menu Item clicked")
                            Logger.d(
                                tag = "App",
                                throwable = null,
                                messageString = "Side Menu Item clicked : $menuItem"
                            )
                            when (menuItem) {
                                MenuItems.HOME -> {
                                    //navController.navigate(WeatherInfoScreenRoute("Tirupati", "India"))
                                    navController.navigate(WeatherListScreenRoute)
                                }

                                MenuItems.PLACES -> {
                                    navController.navigate(WeatherListScreenRoute)
                                }

                                MenuItems.SETTINGS -> {
                                    navController.navigate(SettingsScreenRoute)
                                }
                            }
                            if (drawerState.isOpen) {
                                scope.launch {
                                    drawerState.close()
                                }
                            }
                        })
                    }
                }
            }
        }, drawerState = drawerState) {
            Scaffold(
                topBar = {
                    if (isPrimaryScreenState.value) {
                        TopAppBar(
                            title = { Text(stringResource(Res.string.app_name)) },
                            modifier = Modifier.fillMaxWidth(),
                            colors = TopAppBarColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                scrolledContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                navigationIconContentColor = Color.White,
                                titleContentColor = MaterialTheme.colorScheme.onPrimary,
                                actionIconContentColor = Color.White
                            ),
                            navigationIcon = {
                                IconButton(onClick = {
                                    println("Navigation icon clicked")
                                    if (drawerState.isOpen) {
                                        scope.launch {
                                            drawerState.close()
                                        }
                                    } else {
                                        scope.launch {
                                            drawerState.open()
                                        }
                                    }
                                }) {
                                    Icon(
                                        imageVector = Icons.Default.Menu,
                                        contentDescription = "Home",
                                    )
                                }

                            })
                    }
                },
                bottomBar = {
                    if (isPrimaryScreenState.value) {
                        NavigationBar {
                            val navBackStackEntry = navController.currentBackStackEntryAsState()
                            val currentRoute = navBackStackEntry.value?.destination?.route

                            NavigationBarItem(
                                icon = {
                                    Icon(
                                        Icons.Filled.Place,
                                        contentDescription = "Places Screen"
                                    )
                                },
                                selected = currentRoute == WeatherListScreenRoute::class.qualifiedName,
                                onClick = { //TODO Handle selected state
                                    //navController.navigate(WeatherInfoScreenRoute("Tiruvannamalai", "India"))
                                    navController.navigate(WeatherListScreenRoute)
                                })
                            NavigationBarItem(
                                icon = {
                                    Icon(
                                        Icons.Filled.Settings,
                                        contentDescription = "Settings Screen"
                                    )
                                },
                                selected = currentRoute == SettingsScreenRoute::class.qualifiedName,
                                onClick = {
                                    //navController.navigate(WeatherListScreenRoute)
                                    navController.navigate(SettingsScreenRoute)
                                })
                        }
                    }

                }) { innerPadding ->
                var modifier : Modifier = Modifier.padding()
                modifier = if(isPrimaryScreenState.value) {
                    modifier.padding(innerPadding)
                }else {
                    modifier.padding()
                }
                Box(modifier = modifier ) {
                    NavHost(
                        navController,
                        startDestination = WeatherListScreenRoute
                    ) {
                        composable<WeatherListScreenRoute> {
                            WeatherListScreen() { place ->
                                navController.navigate(
                                    WeatherInfoScreenRoute(
                                        place.city,
                                        place.country
                                    )
                                )
                            }
                        }
                        composable<WeatherInfoScreenRoute> {
                            val weatherInfoScreenRoute = it.toRoute<WeatherInfoScreenRoute>()
                            WeatherInfoScreen(
                                navController,
                                Place(
                                    weatherInfoScreenRoute.city,
                                    weatherInfoScreenRoute.country
                                )
                            )
                        }
                        /*composable<CityWeatherInfoScreenRoute> {
                            val cityWeatherInfoScreenRoute = it.toRoute<CityWeatherInfoScreenRoute>()
                            WeatherInfoScreen(cityWeatherInfoScreenRoute.cityName)
                        }*/

                        composable<SettingsScreenRoute> {
                            SettingsScreen(navController)
                        }
                    }
                }

            }

        }
    }
}