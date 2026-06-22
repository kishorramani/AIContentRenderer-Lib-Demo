package com.kishorramani.aicontentrenderer.library.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kishorramani.aicontentrenderer.library.parser.MarkdownFormatter
import com.kishorramani.aicontentrenderer.library.ui.theme.LocalAiContentTheme

@Composable
fun AiHeading(text: String, level: Int) {
    val theme = LocalAiContentTheme.current
    val style = when (level) {
        1 -> theme.typography.h1
        2 -> theme.typography.h2
        3 -> theme.typography.h3
        4 -> theme.typography.h4
        5 -> theme.typography.h5
        else -> theme.typography.h6
    }
    
    val formattedText = remember(text) { MarkdownFormatter.format(text) }
    
    Text(
        text = formattedText,
        style = style,
        color = theme.colors.onSurface
    )
}

@Composable
fun AiParagraph(text: String) {
    val theme = LocalAiContentTheme.current
    val formattedText = remember(text) { MarkdownFormatter.format(text) }
    Text(
        text = formattedText,
        style = theme.typography.body,
        color = theme.colors.onSurface
    )
}

@Composable
fun AiQuote(text: String, author: String? = null) {
    val theme = LocalAiContentTheme.current
    val formattedText = remember(text) { MarkdownFormatter.format(text) }
    Row(
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .width(4.dp)
                .height(IntrinsicSize.Min)
                .background(theme.colors.quoteBar)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text(
                text = formattedText,
                style = theme.typography.quote,
                color = theme.colors.onSurface
            )
            if (author != null) {
                Text(
                    text = "- $author",
                    style = theme.typography.body.copy(color = theme.colors.onSurfaceVariant),
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
    }
}
