package com.ansisociety.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val AnsisocietyColorScheme = lightColorScheme(
    primary          = TealDark,
    onPrimary        = TextOnDark,
    primaryContainer = TealBright,
    onPrimaryContainer = TextPrimary,

    secondary        = BlueAccent,
    onSecondary      = TextOnDark,
    secondaryContainer = GreenBalance,
    onSecondaryContainer = TextPrimary,

    background       = BackgroundBlue,
    onBackground     = TextPrimary,

    surface          = SurfaceWhite,
    onSurface        = TextPrimary,
    surfaceVariant   = SurfaceGlass,
    onSurfaceVariant = TextSecondary,

    error            = ErrorRed,
    onError          = TextOnDark,
)

@Composable
fun AnsisocietyTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = AnsisocietyColorScheme,
        typography  = AnsisocietyTypography,
        content     = content
    )
}