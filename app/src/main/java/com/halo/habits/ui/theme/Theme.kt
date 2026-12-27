package com.halo.habits.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.wear.compose.material.Colors
import androidx.wear.compose.material.MaterialTheme

val HaloBlack = Color(0xFF000000)
val HaloSurface = Color(0xFF121412)
val HaloMint = Color(0xFF3DDC97)
val HaloOnMint = Color(0xFF042216)
val HaloMuted = Color(0xFF8D968F)
val HaloFg = Color(0xFFF3F6F4)

private val HaloColors = Colors(
    primary = HaloMint,
    primaryVariant = HaloMint,
    secondary = HaloMint,
    secondaryVariant = HaloMint,
    background = HaloBlack,
    surface = HaloSurface,
    error = Color(0xFFEF5350),
    onPrimary = HaloOnMint,
    onSecondary = HaloOnMint,
    onBackground = HaloFg,
    onSurface = HaloFg,
    onError = Color.White,
)

@Composable
fun HaloTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colors = HaloColors,
        content = content,
    )
}
