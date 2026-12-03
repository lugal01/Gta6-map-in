package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Immutable
data class LeonidaSemanticColors(
    val success: Color,
    val successContainer: Color,
    val epic: Color,
    val warning: Color,
    val surfaceDeep: Color,
    val borderSubtle: Color
)

val LocalLeonidaColors = staticCompositionLocalOf {
    LeonidaSemanticColors(
        success = ViceSuccessEmerald,
        successContainer = ViceSuccessContainer,
        epic = ViceEpicViolet,
        warning = VicePalmGold,
        surfaceDeep = ViceNightBackground,
        borderSubtle = ViceOutlineSubtle
    )
}

private val LeonidaDarkColorScheme = darkColorScheme(
    primary = ViceNeonPink,
    onPrimary = ViceNightBackground,
    primaryContainer = ViceNeonPinkContainer,
    onPrimaryContainer = ViceNeonPinkOnContainer,
    secondary = ViceElectricCyan,
    onSecondary = ViceNightBackground,
    secondaryContainer = ViceCyanContainer,
    onSecondaryContainer = ViceCyanOnContainer,
    tertiary = VicePalmGold,
    onTertiary = ViceNightBackground,
    tertiaryContainer = ViceGoldContainer,
    onTertiaryContainer = ViceGoldOnContainer,
    background = ViceNightBackground,
    onBackground = ViceOnDarkPrimary,
    surface = ViceSurfaceBase,
    onSurface = ViceOnDarkPrimary,
    surfaceVariant = ViceSurfaceContainer,
    onSurfaceVariant = ViceOnDarkMuted,
    surfaceContainerLowest = ViceNightBackground,
    surfaceContainerLow = ViceSurfaceBase,
    surfaceContainer = ViceSurfaceContainer,
    surfaceContainerHigh = ViceSurfaceHigh,
    surfaceContainerHighest = Color(0xFF2B3558),
    outline = ViceOutline,
    outlineVariant = ViceOutlineSubtle,
    error = ViceAlertRed,
    onError = ViceNightBackground,
    errorContainer = ViceAlertContainer,
    onErrorContainer = Color(0xFFFFDAD9)
)

private val LeonidaShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun LeonidaTheme(
    content: @Composable () -> Unit
) {
    val semanticColors = LeonidaSemanticColors(
        success = ViceSuccessEmerald,
        successContainer = ViceSuccessContainer,
        epic = ViceEpicViolet,
        warning = VicePalmGold,
        surfaceDeep = ViceNightBackground,
        borderSubtle = ViceOutlineSubtle
    )

    CompositionLocalProvider(LocalLeonidaColors provides semanticColors) {
        MaterialTheme(
            colorScheme = LeonidaDarkColorScheme,
            typography = LeonidaTypography,
            shapes = LeonidaShapes,
            content = content
        )
    }
}
