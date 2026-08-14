package com.example.ui.theme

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

private val DarkColorScheme =
  darkColorScheme(
    primary = DivineGoldLight,
    onPrimary = BhaktiPurpleDark,
    primaryContainer = BhaktiPurpleDark,
    onPrimaryContainer = DivineGoldLight,
    secondary = KesariyaSaffronLight,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFF5D2400),
    onSecondaryContainer = KesariyaContainer,
    tertiary = LotusPink,
    background = DevotionalDarkBg,
    onBackground = DevotionalDarkText,
    surface = DevotionalDarkSurface,
    onSurface = DevotionalDarkText,
    surfaceVariant = DevotionalDarkSurfaceVariant,
    onSurfaceVariant = Color(0xFFD7CCE2),
  )

private val LightColorScheme =
  lightColorScheme(
    primary = BhaktiPurple,
    onPrimary = Color.White,
    primaryContainer = BhaktiPurpleContainer,
    onPrimaryContainer = BhaktiPurpleDark,
    secondary = KesariyaSaffron,
    onSecondary = Color.White,
    secondaryContainer = KesariyaContainer,
    onSecondaryContainer = Color(0xFF4E1600),
    tertiary = DivineGoldDark,
    background = SacredSandBg,
    onBackground = TextPrimaryDark,
    surface = SacredSurface,
    onSurface = TextPrimaryDark,
    surfaceVariant = SacredSurfaceVariant,
    onSurfaceVariant = TextSecondaryDark,
  )

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  // For devotional branding, we default to the curated spiritual palette
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  val colorScheme =
    when {
      dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
        val context = LocalContext.current
        if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
      }
      darkTheme -> DarkColorScheme
      else -> LightColorScheme
    }

  MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}

