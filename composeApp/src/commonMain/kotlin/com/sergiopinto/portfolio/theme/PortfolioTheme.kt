package com.sergiopinto.portfolio.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Immutable
data class PortfolioColors(
    val background: Color,
    val cardSurface: Color,
    val cardSurfaceElevated: Color,
    val cardBorder: Color,
    val cardBorderHighlight: Color,
    val cobaltPrimary: Color,
    val cobaltSoftText: Color,
    val cobaltPillBg: Color,
    val chipBg: Color,
    val chipText: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val textMuted: Color,
    val divider: Color,
    val topBarBg: Color
)

val OneUiDarkPalette = PortfolioColors(
    background = Color(0xFF000000),
    cardSurface = Color(0xFF131722),
    cardSurfaceElevated = Color(0xFF1A202E),
    cardBorder = Color(0xFF232B3B),
    cardBorderHighlight = Color(0xFF2563EB),
    cobaltPrimary = Color(0xFF2563EB),
    cobaltSoftText = Color(0xFF60A5FA),
    cobaltPillBg = Color(0xFF122346),
    chipBg = Color(0xFF1C2333),
    chipText = Color(0xFFCBD5E1),
    textPrimary = Color(0xFFF8FAFC),
    textSecondary = Color(0xFF94A3B8),
    textMuted = Color(0xFF64748B),
    divider = Color(0xFF1F2737),
    topBarBg = Color(0xFF0B0F17)
)

val OneUiLightPalette = PortfolioColors(
    background = Color(0xFFF4F7FB),
    cardSurface = Color(0xFFFFFFFF),
    cardSurfaceElevated = Color(0xFFF8FAFC),
    cardBorder = Color(0xFFE2E8F0),
    cardBorderHighlight = Color(0xFF1D4ED8),
    cobaltPrimary = Color(0xFF1D4ED8),
    cobaltSoftText = Color(0xFF1E40AF),
    cobaltPillBg = Color(0xFFEFF6FF),
    chipBg = Color(0xFFF1F5F9),
    chipText = Color(0xFF334155),
    textPrimary = Color(0xFF0F172A),
    textSecondary = Color(0xFF475569),
    textMuted = Color(0xFF64748B),
    divider = Color(0xFFE2E8F0),
    topBarBg = Color(0xFFFFFFFF)
)

val LocalPortfolioColors = staticCompositionLocalOf { OneUiDarkPalette }

object OneUiShapes {
    val Card = RoundedCornerShape(26.dp)
    val Banner = RoundedCornerShape(22.dp)
    val Pill = RoundedCornerShape(50)
}

private val PortfolioTypography = Typography(
    headlineLarge = TextStyle(
        fontSize = 34.sp,
        lineHeight = 40.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = (-0.5).sp
    ),
    titleLarge = TextStyle(
        fontSize = 19.sp,
        lineHeight = 25.sp,
        fontWeight = FontWeight.SemiBold
    ),
    titleMedium = TextStyle(
        fontSize = 16.sp,
        lineHeight = 22.sp,
        fontWeight = FontWeight.SemiBold
    ),
    bodyMedium = TextStyle(
        fontSize = 14.sp,
        lineHeight = 21.sp,
        fontWeight = FontWeight.Normal
    ),
    labelMedium = TextStyle(
        fontSize = 12.sp,
        lineHeight = 16.sp,
        fontWeight = FontWeight.Medium
    ),
    labelSmall = TextStyle(
        fontSize = 11.sp,
        lineHeight = 14.sp,
        fontWeight = FontWeight.Medium,
        letterSpacing = 0.4.sp
    )
)

@Composable
fun PortfolioTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val customColors = if (darkTheme) OneUiDarkPalette else OneUiLightPalette
    val materialScheme = if (darkTheme) {
        darkColorScheme(
            primary = customColors.cobaltPrimary,
            background = customColors.background,
            surface = customColors.cardSurface,
            onPrimary = Color.White,
            onBackground = customColors.textPrimary,
            onSurface = customColors.textPrimary
        )
    } else {
        lightColorScheme(
            primary = customColors.cobaltPrimary,
            background = customColors.background,
            surface = customColors.cardSurface,
            onPrimary = Color.White,
            onBackground = customColors.textPrimary,
            onSurface = customColors.textPrimary
        )
    }

    CompositionLocalProvider(LocalPortfolioColors provides customColors) {
        MaterialTheme(
            colorScheme = materialScheme,
            typography = PortfolioTypography,
            shapes = Shapes(
                medium = OneUiShapes.Banner,
                large = OneUiShapes.Card
            ),
            content = content
        )
    }
}
