package com.ansisociety.app.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.ansisociety.app.R

val PlayfairDisplay = FontFamily(
    Font(R.font.playfair_display_bold, FontWeight.Bold)
)

val DmSans = FontFamily(
    Font(R.font.dm_sans_regular, FontWeight.Normal),
    Font(R.font.dm_sans_medium,  FontWeight.Medium)
)

val AnsisocietyTypography = Typography(
    // Títulos grandes — Playfair Display
    displayLarge = TextStyle(
        fontFamily = PlayfairDisplay,
        fontWeight  = FontWeight.Bold,
        fontSize    = 40.sp,
        lineHeight  = 48.sp
    ),
    displayMedium = TextStyle(
        fontFamily = PlayfairDisplay,
        fontWeight  = FontWeight.Bold,
        fontSize    = 32.sp,
        lineHeight  = 40.sp
    ),
    headlineLarge = TextStyle(
        fontFamily = PlayfairDisplay,
        fontWeight  = FontWeight.Bold,
        fontSize    = 28.sp,
        lineHeight  = 36.sp
    ),
    headlineMedium = TextStyle(
        fontFamily = PlayfairDisplay,
        fontWeight  = FontWeight.Bold,
        fontSize    = 24.sp,
        lineHeight  = 32.sp
    ),

    // Cuerpo e interfaz — DM Sans
    titleLarge = TextStyle(
        fontFamily = DmSans,
        fontWeight  = FontWeight.Medium,
        fontSize    = 20.sp,
        lineHeight  = 28.sp
    ),
    titleMedium = TextStyle(
        fontFamily = DmSans,
        fontWeight  = FontWeight.Medium,
        fontSize    = 16.sp,
        lineHeight  = 24.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = DmSans,
        fontWeight  = FontWeight.Normal,
        fontSize    = 16.sp,
        lineHeight  = 24.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = DmSans,
        fontWeight  = FontWeight.Normal,
        fontSize    = 14.sp,
        lineHeight  = 20.sp
    ),
    labelLarge = TextStyle(
        fontFamily = DmSans,
        fontWeight  = FontWeight.Medium,
        fontSize    = 14.sp,
        lineHeight  = 20.sp
    ),
    labelMedium = TextStyle(
        fontFamily = DmSans,
        fontWeight  = FontWeight.Normal,
        fontSize    = 12.sp,
        lineHeight  = 16.sp
    )
)