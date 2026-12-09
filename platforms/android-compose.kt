package com.baro.designsystem

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Immutable
data class DSColorScheme(
    val canvas: Color,
    val surface: Color,
    val subtle: Color,
    val tintInfo: Color,
    val border: Color,
    val borderTintInfo: Color,
    val textPrimary: Color,
    val textMuted: Color,
    val textOnSolid: Color,
    val accent: Color,
    val positive: Color,
    val warning: Color,
    val negative: Color,
)

val LightDSColors = DSColorScheme(
    canvas = Color(0xFFF2F2F7),
    surface = Color(0xFFFFFFFF),
    subtle = Color(0xFFF2F2F7),
    tintInfo = Color(0xFFEEF4FF),
    border = Color(0xFFE5E5EA),
    borderTintInfo = Color(0xFFC3DBFF),
    textPrimary = Color(0xFF1D1D1F),
    textMuted = Color(0xFF6E6E73),
    textOnSolid = Color(0xFFFFFFFF),
    accent = Color(0xFF007AFF),
    positive = Color(0xFF34C759),
    warning = Color(0xFFFF9F0A),
    negative = Color(0xFFFF3B30),
)

val DarkDSColors = DSColorScheme(
    canvas = Color(0xFF000000),
    surface = Color(0xFF1C1C1E),
    subtle = Color(0xFF2C2C2E),
    tintInfo = Color(0xFF14253C),
    border = Color(0xFF38383A),
    borderTintInfo = Color(0xFF27507F),
    textPrimary = Color(0xFFF5F5F7),
    textMuted = Color(0xFF98989D),
    textOnSolid = Color(0xFFFFFFFF),
    accent = Color(0xFF0A84FF),
    positive = Color(0xFF32D74B),
    warning = Color(0xFFFF9F0A),
    negative = Color(0xFFFF453A),
)

val DSChartSeries = listOf(
    Color(0xFF0071E3),
    Color(0xFF34C759),
    Color(0xFFFF9F0A),
    Color(0xFFFF453A),
    Color(0xFFAF52DE),
    Color(0xFF5AC8FA),
    Color(0xFFFFD60A),
    Color(0xFFFF375F),
    Color(0xFF64D2FF),
    Color(0xFF30D158),
    Color(0xFFBF5AF2),
    Color(0xFF8E8E93),
)

object DSSpacing {
    val s1 = 4.dp
    val s2 = 8.dp
    val s3 = 12.dp
    val s4 = 16.dp
    val cardPadding = 18.dp
    val s5 = 20.dp
    val s6 = 24.dp
    val s8 = 32.dp
    val s12 = 48.dp
    val minTouchTarget = 48.dp
}

object DSRadius {
    val xs = 6.dp
    val sm = 8.dp
    val control = 10.dp
    val md = 12.dp
    val lg = 16.dp
    val pill = 999.dp
}

object DSType {
    val heroMetric = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.SemiBold,
        fontSize = 30.sp,
        lineHeight = 34.sp,
        fontFeatureSettings = "tnum",
    )
    val kpiMetric = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.SemiBold,
        fontSize = 22.sp,
        lineHeight = 26.sp,
        fontFeatureSettings = "tnum",
    )
}

val DSTypography = Typography(
    headlineLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Bold,
        fontSize = 28.sp,
        lineHeight = 34.sp,
        letterSpacing = (-0.56).sp,
    ),
    titleMedium = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 21.sp,
    ),
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        lineHeight = 21.sp,
    ),
    bodyMedium = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 19.sp,
    ),
    labelMedium = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 13.sp,
        lineHeight = 18.sp,
    ),
    labelSmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.SemiBold,
        fontSize = 11.sp,
        lineHeight = 14.sp,
    ),
)

val LocalDSColors = staticCompositionLocalOf { LightDSColors }

object DSTheme {
    val colors: DSColorScheme
        @Composable get() = LocalDSColors.current
}

@Composable
fun DSTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val dsColors = if (darkTheme) DarkDSColors else LightDSColors
    val materialScheme = if (darkTheme) {
        darkColorScheme(
            primary = dsColors.accent,
            onPrimary = dsColors.textOnSolid,
            background = dsColors.canvas,
            onBackground = dsColors.textPrimary,
            surface = dsColors.surface,
            onSurface = dsColors.textPrimary,
            surfaceVariant = dsColors.subtle,
            onSurfaceVariant = dsColors.textMuted,
            outline = dsColors.border,
            error = dsColors.negative,
            onError = dsColors.textOnSolid,
        )
    } else {
        lightColorScheme(
            primary = dsColors.accent,
            onPrimary = dsColors.textOnSolid,
            background = dsColors.canvas,
            onBackground = dsColors.textPrimary,
            surface = dsColors.surface,
            onSurface = dsColors.textPrimary,
            surfaceVariant = dsColors.subtle,
            onSurfaceVariant = dsColors.textMuted,
            outline = dsColors.border,
            error = dsColors.negative,
            onError = dsColors.textOnSolid,
        )
    }

    val shapes = Shapes(
        small = RoundedCornerShape(DSRadius.sm),
        medium = RoundedCornerShape(DSRadius.md),
        large = RoundedCornerShape(DSRadius.lg),
    )

    CompositionLocalProvider(LocalDSColors provides dsColors) {
        MaterialTheme(
            colorScheme = materialScheme,
            typography = DSTypography,
            shapes = shapes,
            content = content,
        )
    }
}

@Composable
fun DSCard(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    val colors = DSTheme.colors
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(DSRadius.lg),
        color = colors.surface,
        border = BorderStroke(1.dp, colors.border),
        shadowElevation = 1.dp,
    ) {
        Column(
            modifier = Modifier.padding(DSSpacing.cardPadding),
            content = content,
        )
    }
}

@Composable
fun DSBadge(
    text: String,
    color: Color,
    modifier: Modifier = Modifier,
) {
    Text(
        text = text,
        color = color,
        style = MaterialTheme.typography.labelSmall,
        modifier = modifier
            .clip(CircleShape)
            .background(color.copy(alpha = 0.14f))
            .padding(horizontal = 10.dp, vertical = 3.dp),
    )
}

@Composable
fun DSProgressBar(
    progress: Float,
    color: Color,
    modifier: Modifier = Modifier,
) {
    val clamped = progress.coerceIn(0f, 1f)
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(10.dp)
            .clip(CircleShape)
            .background(DSTheme.colors.subtle),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(clamped)
                .fillMaxHeight()
                .clip(CircleShape)
                .background(color),
        )
    }
}
