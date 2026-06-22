# AiContentRenderer

A production-quality Kotlin Multiplatform (KMP) library and demo application for rendering AI-generated content (Markdown and JSON) into Jetpack Compose UI.

## Features

- **Markdown Rendering**: Support for H1-H6, lists, code blocks, tables, quotes, and images.
- **AI JSON Schema**: Render structured JSON directly into native UI components.
- **Streaming Support**: Smoothly animate incoming content with `AiStreamingContent`.
- **Syntax Highlighting**: Built-in highlighting for Kotlin, Java, Python, JS, JSON, XML, SQL.
- **Mermaid Support**: Render Mermaid diagrams using `mermaid.ink`.
- **Custom Components**: Register your own Compose components for custom JSON types.
- **Adaptive UI**: Demo app uses Material 3 Adaptive layouts for multi-pane support.

## Installation

Add the library to your `build.gradle.kts`:

```kotlin
dependencies {
    implementation("com.kishorramani.aicontentrenderer:aicontent-renderer:1.0.0")
}
```

## Quick Start

### Markdown

```kotlin
AiMarkdownRenderer(
    markdown = "# Hello AI\nThis is **Markdown** content.",
    modifier = Modifier.fillMaxSize()
)
```

### JSON

```kotlin
val document = Json.decodeFromString<AiDocument>(jsonString)
AiContentRenderer(document = document)
```

### Streaming

```kotlin
val state = rememberAiStreamingState()
// Update state as tokens arrive
state.update(newText)

AiStreamingContent(state = state)
```

### Custom Components

```kotlin
AiRegistry.register("weather") { params ->
    WeatherCard(location = params["location"])
}
```

## License

MIT License
