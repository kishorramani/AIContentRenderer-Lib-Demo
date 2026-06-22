package com.kishorramani.aicontentrenderer.ui.demos

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.kishorramani.aicontentrenderer.library.models.AiDocument
import com.kishorramani.aicontentrenderer.library.models.AiJson
import com.kishorramani.aicontentrenderer.library.ui.AiContentRenderer
import com.kishorramani.aicontentrenderer.library.ui.AiMarkdownRenderer
import com.kishorramani.aicontentrenderer.library.ui.AiStreamingContent
import com.kishorramani.aicontentrenderer.library.ui.rememberAiStreamingState
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DemoDetailScreen(
    type: DemoType, 
    onBack: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    var showSource by remember { mutableStateOf(value = false) }
    val source = when (type) {
        DemoType.Markdown -> SampleData.markdown
        DemoType.Json -> SampleData.json
        DemoType.Tables -> SampleData.tablesSample
        DemoType.Images -> SampleData.imagesSample
        DemoType.Code -> SampleData.codeSample
        DemoType.Mermaid -> SampleData.mermaid
        DemoType.Custom -> SampleData.customSample
        DemoType.Mixed -> SampleData.mixedSample
        else -> "Source not available for this demo."
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = type.title,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                navigationIcon = {
                    if (onBack != null) {
                        IconButton(onClick = onBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                        }
                    }
                },
                actions = {
                    FilledTonalIconToggleButton(
                        checked = showSource,
                        onCheckedChange = { showSource = it }
                    ) {
                        if (showSource) {
                            Icon(Icons.Default.Visibility, contentDescription = "Show Rendered")
                        } else {
                            Icon(Icons.Default.Code, contentDescription = "Show Source")
                        }
                    }
                }
            )
        },
        modifier = modifier.fillMaxSize()
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            if (showSource) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(0.4f)
                        .animateContentSize(),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = MaterialTheme.shapes.medium
                ) {
                    Box(modifier = Modifier.padding(16.dp).verticalScroll(rememberScrollState())) {
                        Text(
                            text = source,
                            fontFamily = FontFamily.Monospace,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                HorizontalDivider()
            }

            Box(modifier = Modifier.weight(1f)) {
                when (type) {
                    DemoType.Markdown -> AiMarkdownRenderer(markdown = SampleData.markdown)
                    DemoType.Json -> {
                        val document = remember { 
                            AiJson.decodeFromString<AiDocument>(SampleData.json) 
                        }
                        AiContentRenderer(document = document)
                    }
                    DemoType.Streaming -> StreamingDemoContent()
                    DemoType.Tables -> AiMarkdownRenderer(markdown = SampleData.tablesSample)
                    DemoType.Images -> AiMarkdownRenderer(markdown = SampleData.imagesSample)
                    DemoType.Code -> AiMarkdownRenderer(markdown = SampleData.codeSample)
                    DemoType.Mermaid -> AiMarkdownRenderer(markdown = "```mermaid\n${SampleData.mermaid}\n```")
                    DemoType.Custom -> {
                        val document = remember { 
                            AiJson.decodeFromString<AiDocument>(SampleData.customSample)
                        }
                        AiContentRenderer(document = document)
                    }
                    DemoType.Mixed -> AiMarkdownRenderer(markdown = SampleData.mixedSample)
                }
            }
        }
    }
}

@Composable
fun StreamingDemoContent() {
    val state = rememberAiStreamingState()
    
    LaunchedEffect(Unit) {
        val fullText = """
            # Streaming Demo
            
            This content is being streamed token by token.
            
            - **Real-time** updates
            - Smooth animations
            - Partial parsing
            
            ```kotlin
            fun main() {
                println("Streaming...")
            }
            ```
            
            Is it finished? No... wait for it...
            
            Done! ✅
        """.trimIndent()
        
        val words = fullText.split(" ")
        var currentText = ""
        for (word in words) {
            currentText += "$word "
            state.update(currentText)
            delay(100)
        }
        state.update(currentText, complete = true)
    }
    
    AiStreamingContent(state = state)
}
