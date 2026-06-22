package com.kishorramani.aicontentrenderer.library.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.kishorramani.aicontentrenderer.library.ui.theme.LocalAiContentTheme

@Composable
fun AiImage(
    url: String, 
    modifier: Modifier = Modifier,
    altText: String? = null, 
    caption: String? = null
) {
    val theme = LocalAiContentTheme.current

    Column(modifier = modifier) {
        AsyncImage(
            model = url,
            contentDescription = altText ?: caption ?: "AI Image",
            modifier = Modifier
                .fillMaxWidth()
                .clip(theme.shapes.image),
            contentScale = ContentScale.Fit,
            placeholder = ColorPainter(theme.colors.surfaceVariant),
            error = ColorPainter(theme.colors.error.copy(alpha = 0.1f))
        )
        
        if (caption != null) {
            Text(
                text = caption,
                style = theme.typography.body.copy(color = theme.colors.onSurfaceVariant),
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}
