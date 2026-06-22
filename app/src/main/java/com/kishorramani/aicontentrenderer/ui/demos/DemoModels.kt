package com.kishorramani.aicontentrenderer.ui.demos

import kotlinx.serialization.Serializable

@Serializable
sealed class DemoType(val title: String) {
    @Serializable object Markdown : DemoType("Markdown Demo")
    @Serializable object Json : DemoType("JSON Demo")
    @Serializable object Streaming : DemoType("Streaming Demo")
    @Serializable object Tables : DemoType("Tables Demo")
    @Serializable object Images : DemoType("Images Demo")
    @Serializable object Code : DemoType("Code Demo")
    @Serializable object Mermaid : DemoType("Mermaid Demo")
    @Serializable object Custom : DemoType("Custom Components Demo")
    @Serializable object Mixed : DemoType("Mixed AI Response Demo")

    companion object {
        val all = listOf(
            Markdown, Json, Streaming, Tables, Images, Code, Mermaid, Custom, Mixed
        )
    }
}

@Serializable
sealed class AiNavKey : androidx.navigation3.runtime.NavKey {
    @Serializable object Home : AiNavKey()
    @Serializable data class Demo(val type: DemoType) : AiNavKey()
}
