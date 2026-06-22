package com.kishorramani.aicontentrenderer.library.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.kishorramani.aicontentrenderer.library.models.AiContentBlock
import com.kishorramani.aicontentrenderer.library.models.AlertType
import com.kishorramani.aicontentrenderer.library.parser.MarkdownFormatter
import com.kishorramani.aicontentrenderer.library.ui.AiContentBlockItem
import com.kishorramani.aicontentrenderer.library.ui.theme.LocalAiContentTheme

@Composable
fun AiList(items: List<String>, ordered: Boolean) {
    val theme = LocalAiContentTheme.current
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        items.forEachIndexed { index, item ->
            val formattedItem = remember(item) { MarkdownFormatter.format(item) }
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    text = if (ordered) "${index + 1}." else "•",
                    style = theme.typography.body,
                    color = theme.colors.primary,
                    modifier = Modifier.width(28.dp).padding(top = 2.dp)
                )
                Text(
                    text = formattedItem,
                    style = theme.typography.body,
                    color = theme.colors.onSurface,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
fun AiTable(headers: List<String>, rows: List<List<String>>) {
    val theme = LocalAiContentTheme.current
    OutlinedCard(
        shape = theme.shapes.card,
        modifier = Modifier.fillMaxWidth(),
        border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(theme.colors.outline))
    ) {
        Column {
            // Headers
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(theme.colors.surfaceVariant)
                    .padding(8.dp)
            ) {
                headers.forEach { header ->
                    val formattedHeader = remember(header) { MarkdownFormatter.format(header) }
                    Text(
                        text = formattedHeader,
                        style = theme.typography.tableHeader,
                        modifier = Modifier.weight(1f),
                        color = theme.colors.onSurfaceVariant
                    )
                }
            }
            
            // Rows
            rows.forEach { row ->
                HorizontalDivider(color = theme.colors.outline)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                ) {
                    row.forEach { cell ->
                        val formattedCell = remember(cell) { MarkdownFormatter.format(cell) }
                        Text(
                            text = formattedCell,
                            style = theme.typography.tableBody,
                            modifier = Modifier.weight(1f),
                            color = theme.colors.onSurface
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun AiDivider() {
    val theme = LocalAiContentTheme.current
    HorizontalDivider(
        modifier = Modifier.padding(vertical = 8.dp),
        color = theme.colors.divider
    )
}

@Composable
fun AiAlert(text: String, type: AlertType) {
    val theme = LocalAiContentTheme.current
    val (containerColor, contentColor) = when (type) {
        AlertType.INFO -> theme.colors.info.copy(alpha = 0.1f) to theme.colors.info
        AlertType.WARNING -> theme.colors.warning.copy(alpha = 0.1f) to theme.colors.warning
        AlertType.SUCCESS -> theme.colors.success.copy(alpha = 0.1f) to theme.colors.success
        AlertType.ERROR -> theme.colors.error.copy(alpha = 0.1f) to theme.colors.error
    }
    
    val formattedText = remember(text) { MarkdownFormatter.format(text) }
    
    Card(
        colors = CardDefaults.cardColors(containerColor = containerColor),
        shape = theme.shapes.alert,
        modifier = Modifier.fillMaxWidth(),
        border = androidx.compose.foundation.BorderStroke(1.dp, contentColor)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(12.dp)
        ) {
            // Optional icon could be added here
            Text(
                text = formattedText,
                style = theme.typography.body,
                color = theme.colors.onSurface
            )
        }
    }
}

@Composable
fun AiCard(title: String?, content: List<AiContentBlock>) {
    val theme = LocalAiContentTheme.current
    ElevatedCard(
        shape = theme.shapes.card,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(theme.spacing.padding)) {
            if (title != null) {
                Text(
                    text = title,
                    style = theme.typography.h5,
                    modifier = Modifier.padding(bottom = 12.dp)
                )
            }
            content.forEach { block ->
                AiContentBlockItem(block)
                Spacer(modifier = Modifier.height(theme.spacing.itemSpacing))
            }
        }
    }
}

@Composable
fun AiButton(text: String, action: String) {
    val theme = LocalAiContentTheme.current
    Button(
        onClick = { /* Action handled by consumer */ },
        shape = RoundedCornerShape(8.dp)
    ) {
        Text(text = text, style = theme.typography.body)
    }
}
