package com.kishorramani.aicontentrenderer.library.ui

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.kishorramani.aicontentrenderer.library.parser.AiMarkdownParser
import com.kishorramani.aicontentrenderer.library.ui.theme.AiContentDefaults
import com.kishorramani.aicontentrenderer.library.ui.theme.AiContentTheme

@Composable
fun AiMarkdownRenderer(
    markdown: String,
    modifier: Modifier = Modifier,
    theme: AiContentTheme = AiContentDefaults.theme(),
    contentPadding: PaddingValues = PaddingValues(theme.spacing.padding)
) {
    val document = remember(markdown) {
        AiMarkdownParser.parse(markdown)
    }
    
    AiContentRenderer(
        document = document,
        modifier = modifier,
        theme = theme,
        contentPadding = contentPadding
    )
}

@Preview(showBackground = true)
@Composable
fun AiMarkdownRendererPreview() {
    AiMarkdownRenderer(
        markdown = """
            # Heading 1
            ## Heading 2
            This is a paragraph with **bold** and *italic*.
            
            ```kotlin
            fun test() = println("hello")
            ```
            
            | H1 | H2 |
            |----|----|
            | V1 | V2 |
        """.trimIndent()
    )
}

