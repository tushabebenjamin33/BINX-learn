package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val LightColors = lightColorScheme(
    primary = AntiqueGoldPrimary,
    onPrimary = AntiqueGoldOnPrimary,
    primaryContainer = AntiqueGoldPrimaryContainer,
    onPrimaryContainer = AntiqueGoldOnPrimaryContainer,
    secondary = DeepGoldSecondary,
    onSecondary = DeepGoldOnSecondary,
    secondaryContainer = DeepGoldSecondaryContainer,
    onSecondaryContainer = DeepGoldOnSecondaryContainer,
    tertiary = BronzeLightTertiary,
    onTertiary = BronzeLightOnTertiary,
    tertiaryContainer = BronzeLightTertiaryContainer,
    onTertiaryContainer = BronzeLightOnTertiaryContainer,
    background = IvoryBackground,
    onBackground = IvoryOnBackground,
    surface = IvorySurface,
    onSurface = IvoryOnBackground,
    surfaceVariant = IvorySurfaceContainer,
    onSurfaceVariant = IvoryOnSurfaceVariant,
    surfaceContainerLowest = IvorySurfaceLowest,
    surfaceContainerLow = IvorySurfaceLow,
    surfaceContainer = IvorySurfaceContainer,
    surfaceContainerHigh = IvorySurfaceHigh,
    surfaceContainerHighest = IvorySurfaceHighest,
    outline = IvoryOutline,
    outlineVariant = IvoryOutlineVariant,
    error = ErrorCrimson,
    errorContainer = ErrorCrimsonContainer,
)

private val DarkColors = darkColorScheme(
    primary = GoldPrimary,
    onPrimary = GoldOnPrimary,
    primaryContainer = GoldPrimaryContainer,
    onPrimaryContainer = GoldOnPrimaryContainer,
    secondary = ChampagneSecondary,
    onSecondary = ChampagneOnSecondary,
    secondaryContainer = ChampagneSecondaryContainer,
    onSecondaryContainer = ChampagneOnSecondaryContainer,
    tertiary = BronzeTertiary,
    onTertiary = BronzeOnTertiary,
    tertiaryContainer = BronzeTertiaryContainer,
    onTertiaryContainer = BronzeOnTertiaryContainer,
    background = ObsidianBackground,
    onBackground = ObsidianOnBackground,
    surface = ObsidianSurface,
    onSurface = ObsidianOnBackground,
    surfaceVariant = ObsidianSurfaceContainer,
    onSurfaceVariant = ObsidianOnSurfaceVariant,
    surfaceContainerLowest = ObsidianSurfaceLowest,
    surfaceContainerLow = ObsidianSurfaceLow,
    surfaceContainer = ObsidianSurfaceContainer,
    surfaceContainerHigh = ObsidianSurfaceHigh,
    surfaceContainerHighest = ObsidianSurfaceHighest,
    outline = ObsidianOutline,
    outlineVariant = ObsidianOutlineVariant,
    error = ErrorCrimson,
    errorContainer = ErrorCrimsonContainer,
)

val BinxShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun BinxLearnTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = BinxTypography,
        shapes = BinxShapes,
        content = content
    )
}
