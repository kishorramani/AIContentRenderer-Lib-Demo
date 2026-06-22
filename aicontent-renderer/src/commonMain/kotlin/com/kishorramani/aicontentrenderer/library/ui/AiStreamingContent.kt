package com.kishorramani.aicontentrenderer.library.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.expandVertically
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.kishorramani.aicontentrenderer.library.models.AiDocument
import com.kishorramani.aicontentrenderer.library.ui.theme.AiContentDefaults
import com.kishorramani.aicontentrenderer.library.ui.theme.AiContentTheme

@Stable
class AiStreamingState(initialContent: String = "") {
    var fullText by mutableStateOf(initialContent)
        private set
    
    var isComplete by mutableStateOf(false)
        private set

    fun update(text: String, complete: Boolean = false) {
        fullText = text
        isComplete = complete
    }
}

@Composable
fun rememberAiStreamingState(initialContent: String = ""): AiStreamingState {
    return remember { AiStreamingState(initialContent) }
}

@Composable
fun AiStreamingContent(
    state: AiStreamingState,
    modifier: Modifier = Modifier,
    theme: AiContentTheme = AiContentDefaults.theme(),
    contentPadding: PaddingValues = PaddingValues(theme.spacing.padding)
) {
    // For streaming, we typically parse the text as markdown as it comes in
    // To make it smooth, we can use AnimatedVisibility for new blocks
    
    AiMarkdownRenderer(
        markdown = state.fullText,
        modifier = modifier,
        theme = theme,
        contentPadding = contentPadding
    )
}
