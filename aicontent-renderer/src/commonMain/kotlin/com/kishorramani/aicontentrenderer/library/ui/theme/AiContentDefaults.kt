package com.kishorramani.aicontentrenderer.library.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Immutable
data class AiContentColors(
    val primary: Color,
    val onPrimary: Color,
    val surface: Color,
    val onSurface: Color,
    val surfaceVariant: Color,
    val onSurfaceVariant: Color,
    val outline: Color,
    val codeBackground: Color,
    val codeForeground: Color,
    val quoteBar: Color,
    val divider: Color,
    val info: Color,
    val warning: Color,
    val success: Color,
    val error: Color
)

@Immutable
data class AiContentTypography(
    val h1: TextStyle,
    val h2: TextStyle,
    val h3: TextStyle,
    val h4: TextStyle,
    val h5: TextStyle,
    val h6: TextStyle,
    val body: TextStyle,
    val code: TextStyle,
    val quote: TextStyle,
    val tableHeader: TextStyle,
    val tableBody: TextStyle
)

@Immutable
data class AiContentShapes(
    val card: Shape,
    val codeBlock: Shape,
    val alert: Shape,
    val image: Shape
)

@Immutable
data class AiContentSpacing(
    val blockSpacing: Dp,
    val itemSpacing: Dp,
    val padding: Dp
)

@Immutable
data class AiContentTheme(
    val colors: AiContentColors,
    val typography: AiContentTypography,
    val shapes: AiContentShapes,
    val spacing: AiContentSpacing
)

object AiContentDefaults {
    @Composable
    fun theme(): AiContentTheme {
        val materialColors = MaterialTheme.colorScheme
        val materialTypography = MaterialTheme.typography
        
        return AiContentTheme(
            colors = AiContentColors(
                primary = materialColors.primary,
                onPrimary = materialColors.onPrimary,
                surface = materialColors.surface,
                onSurface = materialColors.onSurface,
                surfaceVariant = materialColors.surfaceVariant,
                onSurfaceVariant = materialColors.onSurfaceVariant,
                outline = materialColors.outline,
                codeBackground = materialColors.surfaceVariant.copy(alpha = 0.5f),
                codeForeground = materialColors.onSurfaceVariant,
                quoteBar = materialColors.primary.copy(alpha = 0.5f),
                divider = materialColors.outlineVariant,
                info = Color(0xFF2196F3),
                warning = Color(0xFFFF9800),
                success = Color(0xFF4CAF50),
                error = materialColors.error
            ),
            typography = AiContentTypography(
                h1 = materialTypography.headlineLarge,
                h2 = materialTypography.headlineMedium,
                h3 = materialTypography.headlineSmall,
                h4 = materialTypography.titleLarge,
                h5 = materialTypography.titleMedium,
                h6 = materialTypography.titleSmall,
                body = materialTypography.bodyLarge,
                code = materialTypography.bodyMedium.copy(fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace),
                quote = materialTypography.bodyLarge.copy(fontStyle = androidx.compose.ui.text.font.FontStyle.Italic),
                tableHeader = materialTypography.titleSmall,
                tableBody = materialTypography.bodyMedium
            ),
            shapes = AiContentShapes(
                card = RoundedCornerShape(12.dp),
                codeBlock = RoundedCornerShape(8.dp),
                alert = RoundedCornerShape(8.dp),
                image = RoundedCornerShape(8.dp)
            ),
            spacing = AiContentSpacing(
                blockSpacing = 12.dp,
                itemSpacing = 4.dp,
                padding = 16.dp
            )
        )
    }
}

val LocalAiContentTheme = compositionLocalOf<AiContentTheme> {
    error("No AiContentTheme provided")
}
