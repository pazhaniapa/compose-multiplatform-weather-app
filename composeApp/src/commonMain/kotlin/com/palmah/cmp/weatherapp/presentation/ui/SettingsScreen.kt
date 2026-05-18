package com.palmah.composeweatherapp.presentation.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.palmah.composeweatherapp.presentation.ui.composables.PrimaryActionButton
import com.palmah.composeweatherapp.presentation.ui.composables.SecondaryActionButton
import com.palmah.composeweatherapp.presentation.viewmodel.SettingsViewModel
import compose_multiplatfrom_weather_app.composeapp.generated.resources.Res
import compose_multiplatfrom_weather_app.composeapp.generated.resources.cancel
import compose_multiplatfrom_weather_app.composeapp.generated.resources.save
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import org.koin.mp.KoinPlatform

@Composable
fun SettingsScreen(
    navController: NavController
) {

    val settingsViewModel : SettingsViewModel = remember { KoinPlatform.getKoin().get() }
    val settingsUiState = settingsViewModel.settingsUiState.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        SettingRadioItem(
            settingsUiState.value[0].name,
            isSelected = settingsUiState.value[0].isSelected,
            onClick = {
                settingsViewModel.onSettingsItemSelected(settingsUiState.value[0], true)
            })
        SettingRadioItem(
            settingsUiState.value[1].name,
            isSelected = settingsUiState.value[1].isSelected,
            onClick = {
                settingsViewModel.onSettingsItemSelected(settingsUiState.value[1], true)
            })

        Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Bottom) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                SecondaryActionButton(text = stringResource(Res.string.cancel), onClick = {
                    navController.popBackStack()
                }, modifier = Modifier.weight(0.4f), enabled = true)

                Spacer(modifier = Modifier.weight(0.2f))

                PrimaryActionButton(onClick = {
                    settingsViewModel.onSaveClicked()
                    navController.popBackStack()
                }, text = stringResource(Res.string.save), modifier = Modifier.weight(0.4f))
            }
        }
    }
}

@Composable
fun SettingRadioItem(title: String, isSelected: Boolean, onClick: () -> Unit) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(text = title, fontWeight = FontWeight.Medium, fontSize = 16.sp)

        RadioButton(selected = isSelected, onClick = {
            onClick()
        })
    }

}