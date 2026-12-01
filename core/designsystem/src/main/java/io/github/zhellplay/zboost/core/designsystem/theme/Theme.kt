package io.github.zhellplay.zboost.core.designsystem.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = ZBoostColors.AccentVolt,
    onPrimary = ZBoostColors.BgBase,
    secondary = ZBoostColors.TextSecondary,
    onSecondary = ZBoostColors.TextPrimary,
    background = ZBoostColors.BgBase,
    onBackground = ZBoostColors.TextPrimary,
    surface = ZBoostColors.BgSurface,
    onSurface = ZBoostColors.TextPrimary,
    surfaceVariant = ZBoostColors.BgRaised,
    onSurfaceVariant = ZBoostColors.TextSecondary,
    outline = ZBoostColors.BorderSubtle,
    outlineVariant = ZBoostColors.BorderStrong,
    error = ZBoostColors.StateError,
    onError = ZBoostColors.TextPrimary
)

val LocalZBoostColors = staticCompositionLocalOf { ZBoostColors }
val LocalZBoostTextStyles = staticCompositionLocalOf { ZBoostTextStyles }

@Composable
fun ZBoostTheme(
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(
        LocalZBoostColors provides ZBoostColors,
        LocalZBoostTextStyles provides ZBoostTextStyles
    ) {
        MaterialTheme(
            colorScheme = DarkColorScheme,
            typography = ZBoostTypography,
            shapes = ZBoostShapes,
            content = content
        )
    }
}

object ZBoostTheme {
    val colors: ZBoostColors
        @Composable
        get() = LocalZBoostColors.current

    val textStyles: ZBoostTextStyles
        @Composable
        get() = LocalZBoostTextStyles.current
}
