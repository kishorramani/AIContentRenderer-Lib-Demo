package com.kishorramani.aicontentrenderer.library.parser

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import org.intellij.markdown.MarkdownElementTypes
import org.intellij.markdown.MarkdownTokenTypes
import org.intellij.markdown.ast.ASTNode
import org.intellij.markdown.ast.getTextInNode
import org.intellij.markdown.flavours.gfm.GFMElementTypes
import org.intellij.markdown.flavours.gfm.GFMFlavourDescriptor
import org.intellij.markdown.flavours.gfm.GFMTokenTypes
import org.intellij.markdown.parser.MarkdownParser

object MarkdownFormatter {
    private val flavour = GFMFlavourDescriptor()
    private val parser = MarkdownParser(flavour)

    fun format(text: String): AnnotatedString {
        val rootNode = parser.buildMarkdownTreeFromString(text)
        return buildAnnotatedString {
            // Usually the root is a MARKDOWN_FILE, we want to parse its children
            // but for inline formatting we often just have a single paragraph or similar.
            // If the text is just "bold **text**", the parser wraps it in a paragraph.
            rootNode.children.forEach { node ->
                appendNode(node, text)
            }
        }.trim()
    }

    private fun AnnotatedString.Builder.appendNode(node: ASTNode, source: String) {
        val type = node.type
        val nodeText = node.getTextInNode(source).toString()
        
        when (type) {
            MarkdownTokenTypes.TEXT -> append(nodeText)
            MarkdownTokenTypes.WHITE_SPACE -> append(" ")
            MarkdownTokenTypes.EOL -> append("\n")
            
            MarkdownElementTypes.STRONG -> {
                withStyle(SpanStyle(fontWeight = FontWeight.Bold)) {
                    node.children.forEach { child ->
                        if (!isMarker(child, source)) {
                            appendNode(child, source)
                        }
                    }
                }
            }
            
            MarkdownElementTypes.EMPH -> {
                withStyle(SpanStyle(fontStyle = FontStyle.Italic)) {
                    node.children.forEach { child ->
                        if (!isMarker(child, source)) {
                            appendNode(child, source)
                        }
                    }
                }
            }
            
            GFMElementTypes.STRIKETHROUGH -> {
                withStyle(SpanStyle(textDecoration = TextDecoration.LineThrough)) {
                    node.children.forEach { child ->
                        if (!isMarker(child, source)) {
                            appendNode(child, source)
                        }
                    }
                }
            }
            
            MarkdownElementTypes.CODE_SPAN -> {
                withStyle(SpanStyle(
                    background = Color.LightGray.copy(alpha = 0.2f),
                    fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace
                )) {
                    node.children.forEach { child ->
                        if (!isMarker(child, source)) {
                            appendNode(child, source)
                        }
                    }
                }
            }
            
            MarkdownElementTypes.INLINE_LINK -> {
                val textNode = node.children.find { it.type == MarkdownElementTypes.LINK_TEXT }
                val destinationNode = node.children.find { it.type == MarkdownElementTypes.LINK_DESTINATION }
                
                val linkText = textNode?.let { 
                    it.children
                        .filter { c -> !isMarker(c, source) }
                        .joinToString("") { c -> c.getTextInNode(source).toString() }
                } ?: ""
                
                val url = destinationNode?.getTextInNode(source)?.toString() ?: ""
                
                pushStringAnnotation(tag = "URL", annotation = url)
                withStyle(SpanStyle(color = Color(0xFF2196F3), textDecoration = TextDecoration.Underline)) {
                    append(linkText)
                }
                pop()
            }

            MarkdownElementTypes.PARAGRAPH, 
            MarkdownElementTypes.ATX_1, 
            MarkdownElementTypes.ATX_2, 
            MarkdownElementTypes.ATX_3, 
            MarkdownElementTypes.ATX_4, 
            MarkdownElementTypes.ATX_5, 
            MarkdownElementTypes.ATX_6,
            MarkdownElementTypes.BLOCK_QUOTE -> {
                node.children.forEach { child ->
                    val t = child.type.toString()
                    if (!t.startsWith("ATX_") && t != "BLOCK_QUOTE" && !isMarker(child, source)) {
                        appendNode(child, source)
                    }
                }
            }

            else -> {
                if (node.children.isEmpty()) {
                    if (!isMarker(node, source)) {
                        append(nodeText)
                    }
                } else {
                    node.children.forEach { appendNode(it, source) }
                }
            }
        }
    }

    private fun isMarker(node: ASTNode, source: String): Boolean {
        val type = node.type
        val text = node.getTextInNode(source).toString()
        
        // Explicitly check for marker types and common marker characters
        return type == MarkdownTokenTypes.EMPH || 
               type == MarkdownTokenTypes.BACKTICK || 
               type == GFMTokenTypes.TILDE ||
               type.toString() == "LIST_BULLET" ||
               text == "*" || text == "**" || text == "_" || text == "__" || text == "`" || text == "~~" ||
               text == "[" || text == "]" || text == "(" || text == ")" ||
               (type.toString().startsWith("ATX_") && (text.startsWith("#") || text.endsWith("#")))
    }
    
    private fun AnnotatedString.trim(): AnnotatedString {
        var start = 0
        while (start < length && this[start].isWhitespace()) start++
        var end = length
        while (end > start && this[end - 1].isWhitespace()) end--
        return subSequence(start, end)
    }
}
