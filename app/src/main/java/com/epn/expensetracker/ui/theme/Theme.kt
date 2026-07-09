package com.epn.expensetracker.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = FybecaRed,
    onPrimary = PharmacyWhite,
    primaryContainer = FybecaRedLight,
    onPrimaryContainer = Color(0xFF410002),
    secondary = Color(0xFF775953),
    onSecondary = PharmacyWhite,
    secondaryContainer = Color(0xFFFFDAD6),
    onSecondaryContainer = Color(0xFF2C1713),
    tertiary = Color(0xFF755455),
    onTertiary = PharmacyWhite,
    tertiaryContainer = Color(0xFFFFD9DA),
    onTertiaryContainer = Color(0xFF2B1215),
    background = PharmacyGrayLight,
    onBackground = PharmacyTextPrimary,
    surface = PharmacyWhite,
    onSurface = PharmacyTextPrimary,
    surfaceVariant = Color(0xFFF8F8F8),
    onSurfaceVariant = PharmacyTextSecondary,
    error = FybecaRed,
    onError = PharmacyWhite,
    outline = PharmacyGray
)

@Composable
fun MedicationTrackerTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}
