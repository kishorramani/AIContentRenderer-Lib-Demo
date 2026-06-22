package com.kishorramani.aicontentrenderer.library.parser

import com.kishorramani.aicontentrenderer.library.models.AiContentBlock
import com.kishorramani.aicontentrenderer.library.models.AiDocument
import org.intellij.markdown.MarkdownElementTypes
import org.intellij.markdown.MarkdownTokenTypes
import org.intellij.markdown.ast.ASTNode
import org.intellij.markdown.ast.getTextInNode
import org.intellij.markdown.flavours.gfm.GFMElementTypes
import org.intellij.markdown.flavours.gfm.GFMFlavourDescriptor
import org.intellij.markdown.flavours.gfm.GFMTokenTypes
import org.intellij.markdown.parser.MarkdownParser

object AiMarkdownParser {
    private val flavour = GFMFlavourDescriptor()
    private val parser = MarkdownParser(flavour)

    fun parse(markdown: String): AiDocument {
        val rootNode = parser.buildMarkdownTreeFromString(markdown)
        val blocks = mutableListOf<AiContentBlock>()
        
        rootNode.children.forEach { node ->
            parseBlock(node, markdown)?.let { blocks.add(it) }
        }
        
        return AiDocument(blocks = blocks)
    }

    private fun parseBlock(node: ASTNode, markdown: String): AiContentBlock? {
        return when (node.type) {
            MarkdownElementTypes.ATX_1 -> AiContentBlock.Heading(getText(node, markdown, true), 1)
            MarkdownElementTypes.ATX_2 -> AiContentBlock.Heading(getText(node, markdown, true), 2)
            MarkdownElementTypes.ATX_3 -> AiContentBlock.Heading(getText(node, markdown, true), 3)
            MarkdownElementTypes.ATX_4 -> AiContentBlock.Heading(getText(node, markdown, true), 4)
            MarkdownElementTypes.ATX_5 -> AiContentBlock.Heading(getText(node, markdown, true), 5)
            MarkdownElementTypes.ATX_6 -> AiContentBlock.Heading(getText(node, markdown, true), 6)
            
            MarkdownElementTypes.PARAGRAPH -> {
                val imageNode = findChildRecursively(node, MarkdownElementTypes.IMAGE)
                if (imageNode != null) {
                    parseImageNode(imageNode, markdown)
                } else {
                    val text = node.getTextInNode(markdown).toString().trim()
                    AiContentBlock.Paragraph(text)
                }
            }
            
            MarkdownElementTypes.BLOCK_QUOTE -> AiContentBlock.Quote(getText(node, markdown, true))
            
            MarkdownElementTypes.LIST_ITEM -> null // Handled by lists
            
            MarkdownElementTypes.UNORDERED_LIST -> {
                val items = node.children
                    .filter { it.type == MarkdownElementTypes.LIST_ITEM }
                    .map { getText(it, markdown, true) }
                AiContentBlock.ListBlock(items, ordered = false)
            }
            
            MarkdownElementTypes.ORDERED_LIST -> {
                val items = node.children
                    .filter { it.type == MarkdownElementTypes.LIST_ITEM }
                    .map { getText(it, markdown, true) }
                AiContentBlock.ListBlock(items, ordered = true)
            }
            
            MarkdownElementTypes.CODE_BLOCK, MarkdownElementTypes.CODE_FENCE -> {
                val code = node.getTextInNode(markdown).toString()
                val lang = node.children.find { it.type == MarkdownTokenTypes.FENCE_LANG }?.getTextInNode(markdown)?.toString()
                // Clean up fence and lang
                val lines = code.lines()
                val content = if (lines.size >= 2 && lines.first().startsWith("```")) {
                    lines.drop(1).dropLast(1).joinToString("\n")
                } else {
                    code
                }
                AiContentBlock.Code(content, lang)
            }
            
            MarkdownTokenTypes.HORIZONTAL_RULE -> AiContentBlock.Divider()
            
            GFMElementTypes.TABLE -> parseTable(node, markdown)
            
            else -> null
        }
    }

    private fun parseTable(node: ASTNode, markdown: String): AiContentBlock.Table {
        val header = node.children.find { it.type == GFMElementTypes.HEADER }
        val rows = node.children.filter { it.type == GFMElementTypes.ROW }
        
        val headers = header?.children
            ?.filter { it.type == GFMTokenTypes.CELL }
            ?.map { it.getTextInNode(markdown).toString().trim() }
            ?: emptyList()
            
        val tableRows = rows.map { row ->
            row.children
                .filter { it.type == GFMTokenTypes.CELL }
                .map { it.getTextInNode(markdown).toString().trim() }
        }
        
        return AiContentBlock.Table(headers, tableRows)
    }

    private fun findChildRecursively(node: ASTNode, type: org.intellij.markdown.IElementType): ASTNode? {
        if (node.type == type) return node
        node.children.forEach { child ->
            findChildRecursively(child, type)?.let { return it }
        }
        return null
    }

    private fun parseImageNode(node: ASTNode, markdown: String): AiContentBlock.Image? {
        val linkDestination = findChildRecursively(node, MarkdownElementTypes.LINK_DESTINATION)
        val linkText = findChildRecursively(node, MarkdownElementTypes.LINK_TEXT)
        
        val url = linkDestination?.getTextInNode(markdown)?.toString() ?: return null
        val altText = linkText?.getTextInNode(markdown)?.toString()
            ?.removePrefix("[")?.removeSuffix("]")
            
        return AiContentBlock.Image(url, altText)
    }

    private fun getText(node: ASTNode, markdown: String, trimLeading: Boolean = false): String {
        var text = node.getTextInNode(markdown).toString()
        if (trimLeading) {
            // Very basic markdown stripping for simplicity in this demo
            text = text.replace(Regex("^#+\\s*"), "")
                .replace(Regex("^>\\s*"), "")
                .replace(Regex("^[*+-]\\s+"), "")
                .replace(Regex("^\\d+\\.\\s+"), "")
                .trim()
        }
        return text
    }
}
