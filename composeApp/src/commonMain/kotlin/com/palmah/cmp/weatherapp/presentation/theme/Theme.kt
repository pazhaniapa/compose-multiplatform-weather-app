package com.palmah.learn2

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

internal val LightColorScheme: ColorScheme = lightColorScheme(
    primary = LightPrimary,
    onPrimary = LightOnPrimary,
    background = LightBackground,
    onBackground = LightTextColor,
    surface = LightSurface,
    onSurface = LightTextColor,
    // Add other Material 3 colors as needed, using your light theme colors
)

internal val DarkColorScheme: ColorScheme = darkColorScheme(
    primary = DarkPrimary,
    onPrimary = DarkOnPrimary,
    background = DarkBackground,
    onBackground = DarkTextColor,
    surface = DarkSurface,
    onSurface = DarkTextColor,
    // Add other Material 3 colors as needed, using your dark theme colors
)

data class AppColors(val buttonColor : Color)

val lightAppColor = AppColors(buttonColor = LightButtonColor)
val darkAppColor = AppColors(buttonColor = DarkButtonColor)

val localAppColors = staticCompositionLocalOf { lightAppColor }

object AppTheme {
    val colors : AppColors
        @Composable
        @ReadOnlyComposable
        get() = localAppColors.current
}


@Composable
fun MyAppTheme(darkTheme : Boolean = isSystemInDarkTheme(), content : @Composable () -> Unit) {
    val colorScheme = if(darkTheme){
        DarkColorScheme
    } else {
        LightColorScheme
    }

    val appColors = if(darkTheme) {
        darkAppColor
    } else {
        lightAppColor
    }

    CompositionLocalProvider(
        localAppColors provides appColors
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography(), // Define your Typography (see step 6)
            shapes = Shapes(),       // Define your Shapes (see step 6)
            content = content
        )
    }

}

