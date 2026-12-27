package com.example.generatedapp.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = Color(D_Primary),
    onPrimary = Color(D_OnPrimary),
    primaryContainer = Color(D_PrimaryContainer),
    onPrimaryContainer = Color(D_OnPrimaryContainer),
    secondary = Color(D_Secondary),
    onSecondary = Color(D_OnSecondary),
    secondaryContainer = Color(D_SecondaryContainer),
    onSecondaryContainer = Color(D_OnSecondaryContainer),
    background = Color(D_Background),
    onBackground = Color(D_OnBackground),
    surface = Color(D_Surface),
    onSurface = Color(D_OnSurface),
    surfaceVariant = Color(D_SurfaceVariant),
    onSurfaceVariant = Color(D_OnSurfaceVariant),
    error = Color(D_Error),
    onError = Color(D_OnError)
)

private val LightColorScheme = lightColorScheme(
    primary = Color(L_Primary),
    onPrimary = Color(L_OnPrimary),
    primaryContainer = Color(L_PrimaryContainer),
    onPrimaryContainer = Color(L_OnPrimaryContainer),
    secondary = Color(L_Secondary),
    onSecondary = Color(L_OnSecondary),
    secondaryContainer = Color(L_SecondaryContainer),
    onSecondaryContainer = Color(L_OnSecondaryContainer),
    background = Color(L_Background),
    onBackground = Color(L_OnBackground),
    surface = Color(L_Surface),
    onSurface = Color(L_OnSurface),
    surfaceVariant = Color(L_SurfaceVariant),
    onSurfaceVariant = Color(L_OnSurfaceVariant),
    error = Color(L_Error),
    onError = Color(L_OnError)
)

private const val L_Primary = 0xFF4F378B
private const val L_OnPrimary = 0xFFFFFFFF
private const val L_PrimaryContainer = 0xFFEADDFF
private const val L_OnPrimaryContainer = 0xFF21005D
private const val L_Secondary = 0xFF625B71
private const val L_OnSecondary = 0xFFFFFFFF
private const val L_SecondaryContainer = 0xFFE8DEF8
private const val L_OnSecondaryContainer = 0xFF1D192B
private const val L_Background = 0xFFFEF7FF
private const val L_OnBackground = 0xFF1D1B20
private const val L_Surface = 0xFFFEF7FF
private const val L_OnSurface = 0xFF1D1B20
private const val L_SurfaceVariant = 0xFFE7E0EC
private const val L_OnSurfaceVariant = 0xFF49454F
private const val L_Error = 0xFFB3261E
private const val L_OnError = 0xFFFFFFFF

private const val D_Primary = 0xFFD0BCFF
private const val D_OnPrimary = 0xFF381E72
private const val D_PrimaryContainer = 0xFF4F378B
private const val D_OnPrimaryContainer = 0xFFEADDFF
private const val D_Secondary = 0xFFCCC2DC
private const val D_OnSecondary = 0xFF332D41
private const val D_SecondaryContainer = 0xFF4A4458
private const val D_OnSecondaryContainer = 0xFFE8DEF8
private const val D_Background = 0xFF141218
private const val D_OnBackground = 0xFFE6E1E5
private const val D_Surface = 0xFF141218
private const val D_OnSurface = 0xFFE6E1E5
private const val D_SurfaceVariant = 0xFF49454F
private const val D_OnSurfaceVariant = 0xFFCAC4D0
private const val D_Error = 0xFFF2B8B5
private const val D_OnError = 0xFF601410

@Composable
fun MinimalNotebookAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = androidx.compose.ui.platform.LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.surface.toArgb()
            window.navigationBarColor = colorScheme.surface.toArgb()
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = !darkTheme
                isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}