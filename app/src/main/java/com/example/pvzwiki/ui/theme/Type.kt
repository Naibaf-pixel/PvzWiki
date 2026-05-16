package com.example.pvzwiki.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.pvzwiki.R

// Set of Material typography styles to start with

val LuckiestGuy = FontFamily(Font(R.font.luckiestguyregular))
val Bangers = FontFamily(Font(R.font.bangersregular))
val LilitaOne = FontFamily(Font(R.font.lilitaoneregular))

val PvzTypography = Typography(
    displayLarge = TextStyle(
        fontFamily = LuckiestGuy,
        fontSize = 32.sp
    ),
    titleLarge = TextStyle(
        fontFamily = Bangers,
        fontSize = 24.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = LilitaOne,
        fontSize = 16.sp
    )
    // Puedes personalizar más estilos según lo que uses
    /* Other default text styles to override
    titleLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp
    ),
    labelSmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp
    )
    */
)