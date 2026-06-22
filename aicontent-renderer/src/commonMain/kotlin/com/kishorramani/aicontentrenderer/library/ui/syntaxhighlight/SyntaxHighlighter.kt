package com.kishorramani.aicontentrenderer.library.ui.syntaxhighlight

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle

object SyntaxHighlighter {
    private val keywordColor = Color(0xFFD73A49)
    private val stringColor = Color(0xFF032F62)
    private val commentColor = Color(0xFF6A737D)
    private val numberColor = Color(0xFF005CC5)
    private val functionColor = Color(0xFF6F42C1)

    fun highlight(code: String, language: String?): AnnotatedString {
        if (language == null) return AnnotatedString(code)
        
        return when (language.lowercase()) {
            "kotlin", "java" -> highlightJVM(code)
            "python" -> highlightPython(code)
            "js", "javascript", "typescript", "ts" -> highlightJS(code)
            "json" -> highlightJSON(code)
            "xml", "html" -> highlightXML(code)
            "sql" -> highlightSQL(code)
            else -> AnnotatedString(code)
        }
    }

    private fun highlightJVM(code: String): AnnotatedString = buildAnnotatedString {
        val keywords = listOf(
            "package", "import", "class", "interface", "fun", "val", "var",
            "if", "else", "when", "for", "while", "return", "public", "private",
            "protected", "internal", "override", "open", "abstract", "final",
            "object", "companion", "data", "sealed", "enum", "try", "catch", "finally",
            "throw", "as", "is", "in", "this", "super", "null", "true", "false"
        )
        
        highlightWithRegex(code, keywords)
    }

    private fun highlightPython(code: String): AnnotatedString = buildAnnotatedString {
        val keywords = listOf(
            "def", "class", "if", "elif", "else", "for", "while", "return",
            "import", "from", "as", "try", "except", "finally", "raise",
            "with", "yield", "lambda", "global", "nonlocal", "and", "or", "not",
            "is", "in", "None", "True", "False"
        )
        highlightWithRegex(code, keywords)
    }

    private fun highlightJS(code: String): AnnotatedString = buildAnnotatedString {
        val keywords = listOf(
            "const", "let", "var", "function", "class", "if", "else", "for",
            "while", "do", "switch", "case", "default", "break", "continue",
            "return", "try", "catch", "finally", "throw", "import", "export",
            "from", "as", "default", "async", "await", "await", "yield",
            "this", "super", "null", "undefined", "true", "false"
        )
        highlightWithRegex(code, keywords)
    }

    private fun highlightJSON(code: String): AnnotatedString = buildAnnotatedString {
        // Simple JSON highlighting: keys vs values
        val regex = Regex("\"([^\"]*)\"|([-+]?\\d*\\.?\\d+)|true|false|null")
        var lastIndex = 0
        regex.findAll(code).forEach { match ->
            append(code.substring(lastIndex, match.range.first))
            val value = match.value
            when {
                value.startsWith("\"") -> {
                    val isKey = code.getOrNull(match.range.last + 1) == ':'
                    withStyle(SpanStyle(color = if (isKey) keywordColor else stringColor)) {
                        append(value)
                    }
                }
                value == "true" || value == "false" || value == "null" -> {
                    withStyle(SpanStyle(color = keywordColor, fontWeight = FontWeight.Bold)) {
                        append(value)
                    }
                }
                else -> { // Number
                    withStyle(SpanStyle(color = numberColor)) {
                        append(value)
                    }
                }
            }
            lastIndex = match.range.last + 1
        }
        append(code.substring(lastIndex))
    }

    private fun highlightXML(code: String): AnnotatedString = buildAnnotatedString {
        val regex = Regex("<[^>]+>|<!--.*?-->")
        var lastIndex = 0
        regex.findAll(code).forEach { match ->
            append(code.substring(lastIndex, match.range.first))
            val value = match.value
            if (value.startsWith("<!--")) {
                withStyle(SpanStyle(color = commentColor)) {
                    append(value)
                }
            } else {
                withStyle(SpanStyle(color = keywordColor)) {
                    append(value)
                }
            }
            lastIndex = match.range.last + 1
        }
        append(code.substring(lastIndex))
    }

    private fun highlightSQL(code: String): AnnotatedString = buildAnnotatedString {
        val keywords = listOf(
            "SELECT", "FROM", "WHERE", "INSERT", "UPDATE", "DELETE", "CREATE",
            "DROP", "ALTER", "TABLE", "INDEX", "AND", "OR", "NOT", "IN",
            "LIKE", "BETWEEN", "IS", "NULL", "ORDER", "BY", "GROUP", "HAVING",
            "JOIN", "LEFT", "RIGHT", "INNER", "OUTER", "ON", "UNION", "ALL",
            "VALUES", "INTO", "SET", "DEFAULT", "PRIMARY", "KEY", "FOREIGN", "REFERENCES"
        )
        highlightWithRegex(code, keywords, caseInsensitive = true)
    }

    private fun AnnotatedString.Builder.highlightWithRegex(
        code: String,
        keywords: List<String>,
        caseInsensitive: Boolean = false
    ) {
        val keywordPattern = keywords.joinToString("|") { "\\b$it\\b" }
        val regex = Regex(
            "(\"\"\"[\\s\\S]*?\"\"\"|\"[^\"\\n]*\"|'[^'\\n]*')|" + // Strings
            "(//.*|#.*|/\\*[\\s\\S]*?\\*/)|" + // Comments
            "($keywordPattern)|" + // Keywords
            "(\\b\\d+\\b)|" + // Numbers
            "(\\b\\w+(?=\\s*\\())", // Functions
            if (caseInsensitive) setOf(RegexOption.IGNORE_CASE) else emptySet()
        )

        var lastIndex = 0
        regex.findAll(code).forEach { match ->
            append(code.substring(lastIndex, match.range.first))
            val groups = match.groups
            when {
                groups[1] != null -> withStyle(SpanStyle(color = stringColor)) { append(match.value) }
                groups[2] != null -> withStyle(SpanStyle(color = commentColor)) { append(match.value) }
                groups[3] != null -> withStyle(SpanStyle(color = keywordColor, fontWeight = FontWeight.Bold)) { append(match.value) }
                groups[4] != null -> withStyle(SpanStyle(color = numberColor)) { append(match.value) }
                groups[5] != null -> withStyle(SpanStyle(color = functionColor)) { append(match.value) }
                else -> append(match.value)
            }
            lastIndex = match.range.last + 1
        }
        append(code.substring(lastIndex))
    }
}
