package com.kishorramani.aicontentrenderer.library.ui

import androidx.compose.runtime.Composable

object AiRegistry {
    private val customComponents = mutableMapOf<String, @Composable (Map<String, Any>) -> Unit>()

    fun register(type: String, component: @Composable (Map<String, Any>) -> Unit) {
        customComponents[type] = component
    }

    @Composable
    fun RenderCustom(type: String, params: Map<String, Any>) {
        customComponents[type]?.invoke(params)
    }
    
    fun hasComponent(type: String): Boolean = customComponents.containsKey(type)
}
