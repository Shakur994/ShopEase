package com.example.shopease.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

val Primary    = Color(0xFF1C1C1E)   // near-black
val Accent     = Color(0xFFBFA46A)   // warm gold
val Background = Color(0xFFF7F5F2)   // warm off-white
val Surface    = Color(0xFFFFFFFF)
val TextMuted  = Color(0xFF8E8E93)
val Success    = Color(0xFF34C759)

private val Colors = lightColorScheme(
    primary     = Primary,
    secondary   = Accent,
    background  = Background,
    surface     = Surface,
    onPrimary   = Color.White,
    onBackground = Primary,
    onSurface   = Primary
)

@Composable
fun ShopEaseTheme(content: @Composable () -> Unit) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = Colors.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
        }
    }
    MaterialTheme(colorScheme = Colors, content = content)
}
