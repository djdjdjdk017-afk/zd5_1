package com.example.itspecialtiescatalog.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

val Burgundy = Color(0xFF24001C)
val Lime = Color(0xFFF4FF75)
val DarkBrown = Color(0xFF1A0902)

val White = Color(0xFFFFFFFF)
val LightYellow = Color(0xFFFFF5B0)
val DarkBurgundy = Color(0xFF3B1832)

val LightColors = lightColorScheme(
    primary = Burgundy,
    onPrimary = Lime,
    secondary = Burgundy,
    onSecondary = Lime,
    background = Lime,
    onBackground = DarkBrown,
    surface = White,
    onSurface = DarkBrown,
    surfaceVariant = LightYellow,
    onSurfaceVariant = Burgundy
)

val DarkColors = darkColorScheme(
    primary = Lime,
    onPrimary = Burgundy,
    secondary = Lime,
    onSecondary = DarkBrown,
    background = DarkBrown,
    onBackground = Lime,
    surface = Burgundy,
    onSurface = Lime,
    surfaceVariant = DarkBurgundy,
    onSurfaceVariant = Lime
)
