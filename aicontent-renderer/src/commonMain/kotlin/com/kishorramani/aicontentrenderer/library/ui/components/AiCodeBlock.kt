package com.kishorramani.aicontentrenderer.library.ui.components

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import com.kishorramani.aicontentrenderer.library.ui.syntaxhighlight.SyntaxHighlighter
import com.kishorramani.aicontentrenderer.library.ui.theme.LocalAiContentTheme
import kotlin.io.encoding.Base64
import kotlin.io.encoding.ExperimentalEncodingApi

@OptIn(ExperimentalEncodingApi::class)
@Composable
fun AiCodeBlock(code: String, language: String? = null) {
    val theme = LocalAiContentTheme.current
    
    if (language?.lowercase() == "mermaid") {
        MermaidRenderer(code)
        return
    }

    OutlinedCard(
        colors = CardDefaults.outlinedCardColors(
            containerColor = theme.colors.codeBackground
        ),
        shape = theme.shapes.codeBlock,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            if (language != null) {
                Text(
                    text = language.uppercase(),
                    style = theme.typography.code.copy(
                        color = theme.colors.primary,
                        fontFamily = FontFamily.SansSerif
                    ),
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }
            
            Box(modifier = Modifier.horizontalScroll(rememberScrollState())) {
                Text(
                    text = SyntaxHighlighter.highlight(code, language),
                    style = theme.typography.code,
                    color = theme.colors.codeForeground
                )
            }
        }
    }
}

@OptIn(ExperimentalEncodingApi::class)
@Composable
fun MermaidRenderer(spec: String) {
    val theme = LocalAiContentTheme.current
    val isDark = androidx.compose.foundation.isSystemInDarkTheme()
    
    // Modern mermaid.ink prefers a base64 encoded JSON state
    // We'll build this JSON manually to avoid adding extra serializable classes
    // but we must escape the spec string.
    val escapedSpec = spec.replace("\\", "\\\\")
        .replace("\"", "\\\"")
        .replace("\n", "\\n")
    
    val mermaidTheme = if (isDark) "dark" else "default"
    val jsonState = """{"code":"$escapedSpec","mermaid":{"theme":"$mermaidTheme"}}"""
    
    // Base64 encode the JSON state
    val encoded = Base64.UrlSafe.encode(jsonState.encodeToByteArray())
        .replace("=", "") // Remove padding for cleaner URL

    // Remove scale as it requires width/height. Use a large width for better quality.
    // Explicitly set bgColor in the query as well to ensure the server knows the target contrast.
    val bgColor = if (isDark) "1e1e1e" else "ffffff"
    val url = "https://mermaid.ink/img/$encoded?bgColor=$bgColor&width=1000"
    
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "Mermaid Diagram",
            style = theme.typography.h6,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        
        Surface(
            color = if (isDark) androidx.compose.ui.graphics.Color(0xFF1E1E1E) else androidx.compose.ui.graphics.Color.White,
            shape = theme.shapes.image,
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
            border = androidx.compose.foundation.BorderStroke(1.dp, theme.colors.outline.copy(alpha = 0.2f))
        ) {
            AiImage(
                url = url, 
                altText = "Mermaid Diagram",
                modifier = Modifier.padding(16.dp).fillMaxWidth()
            )
        }
    }
}
