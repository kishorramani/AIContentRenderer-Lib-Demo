package com.kishorramani.aicontentrenderer.library.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import com.kishorramani.aicontentrenderer.library.models.AiContentBlock
import com.kishorramani.aicontentrenderer.library.models.AiDocument
import com.kishorramani.aicontentrenderer.library.models.AlertType
import com.kishorramani.aicontentrenderer.library.ui.components.*
import com.kishorramani.aicontentrenderer.library.ui.theme.AiContentDefaults
import com.kishorramani.aicontentrenderer.library.ui.theme.AiContentTheme
import com.kishorramani.aicontentrenderer.library.ui.theme.LocalAiContentTheme
import com.kishorramani.aicontentrenderer.library.ui.AiRegistry

@Composable
fun AiContentRenderer(
    document: AiDocument,
    modifier: Modifier = Modifier,
    theme: AiContentTheme = AiContentDefaults.theme(),
    contentPadding: PaddingValues = PaddingValues(theme.spacing.padding)
) {
    CompositionLocalProvider(LocalAiContentTheme provides theme) {
        LazyColumn(
            modifier = modifier,
            contentPadding = contentPadding,
            verticalArrangement = Arrangement.spacedBy(theme.spacing.blockSpacing)
        ) {
            items(document.blocks) { block ->
                AiContentBlockItem(block)
            }
        }
    }
}

@Composable
fun AiContentBlockItem(block: AiContentBlock) {
    when (block) {
        is AiContentBlock.Heading -> AiHeading(block.text, block.level)
        is AiContentBlock.Paragraph -> AiParagraph(block.text)
        is AiContentBlock.Quote -> AiQuote(block.text, block.author)
        is AiContentBlock.ListBlock -> AiList(block.items, block.ordered)
        is AiContentBlock.NumberedList -> AiList(block.items, ordered = true)
        is AiContentBlock.Image -> AiImage(url = block.url, altText = block.altText, caption = block.caption)
        is AiContentBlock.Code -> AiCodeBlock(block.code, block.language)
        is AiContentBlock.Table -> AiTable(block.headers, block.rows)
        is AiContentBlock.Divider -> AiDivider()
        is AiContentBlock.Alert -> AiAlert(block.text, block.type)
        is AiContentBlock.InfoBox -> AiAlert(block.text, AlertType.INFO)
        is AiContentBlock.WarningBox -> AiAlert(block.text, AlertType.WARNING)
        is AiContentBlock.SuccessBox -> AiAlert(block.text, AlertType.SUCCESS)
        is AiContentBlock.Card -> AiCard(block.title, block.content)
        is AiContentBlock.Button -> AiButton(block.text, block.action)
        is AiContentBlock.Custom -> AiRegistry.RenderCustom(block.componentType, block.params)
    }
}
