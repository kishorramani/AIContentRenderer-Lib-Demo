package com.kishorramani.aicontentrenderer.library.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AiDocument(
    val type: String? = "article",
    val title: String? = null,
    @SerialName("sections")
    val blocks: List<AiContentBlock> = emptyList(),
    val metadata: Map<String, String> = emptyMap()
)

@Serializable
sealed class AiContentBlock {
    @Serializable
    @SerialName("heading")
    data class Heading(
        @SerialName("content") val text: String,
        val level: Int = 1
    ) : AiContentBlock()
    
    @Serializable
    @SerialName("paragraph")
    data class Paragraph(@SerialName("content") val text: String) : AiContentBlock()
    
    @Serializable
    @SerialName("quote")
    data class Quote(
        @SerialName("content") val text: String,
        val author: String? = null
    ) : AiContentBlock()
    
    @Serializable
    @SerialName("list")
    data class ListBlock(
        val items: List<String>,
        val ordered: Boolean = false
    ) : AiContentBlock()

    @Serializable
    @SerialName("numbered_list")
    data class NumberedList(val items: List<String>) : AiContentBlock()
    
    @Serializable
    @SerialName("image")
    data class Image(
        val url: String,
        @SerialName("alt") val altText: String? = null,
        val caption: String? = null
    ) : AiContentBlock()
    
    @Serializable
    @SerialName("code")
    data class Code(
        @SerialName("content") val code: String,
        val language: String? = null
    ) : AiContentBlock()
    
    @Serializable
    @SerialName("table")
    data class Table(val headers: List<String>, val rows: List<List<String>>) : AiContentBlock()
    
    @Serializable
    @SerialName("divider")
    data class Divider(val style: String? = null) : AiContentBlock()
    
    @Serializable
    @SerialName("card")
    data class Card(val title: String? = null, val content: List<AiContentBlock>) : AiContentBlock()
    
    @Serializable
    @SerialName("alert")
    data class Alert(
        @SerialName("content") val text: String,
        val type: AlertType
    ) : AiContentBlock()

    @Serializable
    @SerialName("info_box")
    data class InfoBox(@SerialName("content") val text: String) : AiContentBlock()

    @Serializable
    @SerialName("warning_box")
    data class WarningBox(@SerialName("content") val text: String) : AiContentBlock()

    @Serializable
    @SerialName("success_box")
    data class SuccessBox(@SerialName("content") val text: String) : AiContentBlock()
    
    @Serializable
    @SerialName("button")
    data class Button(val text: String, val action: String) : AiContentBlock()

    @Serializable
    @SerialName("custom")
    data class Custom(val componentType: String, val params: Map<String, String> = emptyMap()) : AiContentBlock()
}

@Serializable
enum class AlertType {
    INFO, WARNING, SUCCESS, ERROR
}
