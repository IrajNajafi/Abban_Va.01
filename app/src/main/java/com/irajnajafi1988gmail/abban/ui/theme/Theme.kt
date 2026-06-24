package com.irajnajafi1988gmail.abban.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF8C9EFF),
    onPrimary = Color(0xFF0A0F2C),

    secondary = Color(0xFF7986CB),
    onSecondary = Color.Black,

    background = Color(0xFF0F111A),
    onBackground = Color(0xFFECECEC),

    surface = Color(0xFF151823),
    onSurface = Color(0xFFECECEC),

    surfaceVariant = Color(0xFF2A2F3A),
    onSurfaceVariant = Color(0xFFC4C6D0),

    outline = Color(0xFF3A3F4B),
    outlineVariant = Color(0xFF2C313C),

    secondaryContainer = Color(0xFF2C3550),
    onSecondaryContainer = Color(0xFFB3C0FF)
)

val LightColorScheme = lightColorScheme(
    primary = Color(0xFF3F51B5), // آبی اصلی
    onPrimary = Color.White,


    secondary = Color(0xFF5C6BC0),
    onSecondary = Color.White,

    background = Color(0xFFF6F7FB),
    onBackground = Color(0xFF1C1C1C),

    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF1C1C1C),

    surfaceVariant = Color(0xFFE6E8F0), // خاکستری نرم کارت‌ها
    onSurfaceVariant = Color(0xFF44474F),

    outline = Color(0xFFB0B3BA),
    outlineVariant = Color(0xFFE1E3EA),

    secondaryContainer = Color(0xFFE8EAF6),
    onSecondaryContainer = Color(0xFF1A237E)
)


    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */


@Composable
fun AbbanTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}