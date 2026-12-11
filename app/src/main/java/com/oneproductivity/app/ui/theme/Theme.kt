package com.oneproductivity.app.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

enum class AppTheme { LIGHT, DARK, SYSTEM }

private val LightScheme = lightColorScheme(
    primary              = OneBlue_Light_Primary,
    onPrimary            = OneBlue_Light_OnPrimary,
    primaryContainer     = OneBlue_Light_Container,
    onPrimaryContainer   = OneBlue_Light_OnCont,
    secondary            = OneLav_Light_Secondary,
    onSecondary          = OneLav_Light_OnSec,
    secondaryContainer   = OneLav_Light_SecCont,
    onSecondaryContainer = OneLav_Light_OnSecCont,
    tertiary             = OneTeal_Light_Tertiary,
    onTertiary           = OneTeal_Light_OnTer,
    surface              = OneSurface_Light,
    surfaceVariant       = OneSurfaceVariant_Light,
    onSurface            = OneOnSurface_Light,
    onSurfaceVariant     = OneOnSurfaceVariant_Light,
    outline              = OneOutline_Light,
)

private val DarkScheme = darkColorScheme(
    primary              = OneBlue_Dark_Primary,
    onPrimary            = OneBlue_Dark_OnPrimary,
    primaryContainer     = OneBlue_Dark_Container,
    onPrimaryContainer   = OneBlue_Dark_OnCont,
    secondary            = OneLav_Dark_Secondary,
    onSecondary          = OneLav_Dark_OnSec,
    secondaryContainer   = OneLav_Dark_SecCont,
    onSecondaryContainer = OneLav_Dark_OnSecCont,
    tertiary             = OneTeal_Dark_Tertiary,
    onTertiary           = OneTeal_Dark_OnTer,
    surface              = OneSurface_Dark,
    surfaceVariant       = OneSurfaceVariant_Dark,
    onSurface            = OneOnSurface_Dark,
    onSurfaceVariant     = OneOnSurfaceVariant_Dark,
    outline              = OneOutline_Dark,
)

@Composable
fun OneProductivityTheme(
    theme: AppTheme = AppTheme.SYSTEM,
    content: @Composable () -> Unit
) {
    val dark = when (theme) {
        AppTheme.LIGHT  -> false
        AppTheme.DARK   -> true
        AppTheme.SYSTEM -> isSystemInDarkTheme()
    }
    val scheme = if (dark) DarkScheme else LightScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = !dark
                isAppearanceLightNavigationBars = !dark
            }
        }
    }

    MaterialTheme(
        colorScheme = scheme,
        typography = OneTypography,
        content = content
    )
}
