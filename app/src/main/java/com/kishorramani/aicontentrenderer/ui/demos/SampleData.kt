package com.kishorramani.aicontentrenderer.ui.demos

object SampleData {
    val markdown = """
        # Markdown Features
        
        ## Text Formatting
        - **Bold text**
        - *Italic text*
        - ~~Strikethrough~~ (if supported)
        - `Inline code`
        - [Link to Google](https://google.com)
        
        ## Lists
        1. First item
        2. Second item
           - Nested item A
           - Nested item B
        3. Third item
        
        ## Quote
        > AI is not just about technology, it's about how we use it to solve real-world problems.
        
        ## Code
        ```kotlin
        fun hello() {
            println("Hello World")
        }
        ```
        
        ## Image
        ![AI Technology](https://images.unsplash.com/photo-1677442136019-21780ecad995?auto=format&fit=crop&w=1200&q=80)
        
        ## Table
        | Name | Role | Status |
        |---|---|---|
        | John Doe | Engineer | Active |
        | Jane Smith | Designer | Pending |
    """.trimIndent()

    val json = """
        {
          "type": "article",
          "title": "AI Documentation",
          "sections": [
            {
              "type": "heading",
              "content": "Introduction",
              "level": 2
            },
            {
              "type": "paragraph",
              "content": "This is a sample article rendered from a JSON schema."
            },
            {
              "type": "info_box",
              "content": "Pro tip: You can use custom components in your JSON!"
            },
            {
              "type": "card",
              "title": "Feature Highlights",
              "content": [
                {
                  "type": "paragraph",
                  "content": "1. Multi-platform support"
                },
                {
                  "type": "paragraph",
                  "content": "2. High performance"
                }
              ]
            },
            {
              "type": "button",
              "text": "Get Started",
              "action": "navigate_start"
            },
            {
              "type": "custom",
              "componentType": "weather",
              "params": {
                "location": "San Francisco",
                "temp": "18"
              }
            }
          ]
        }
    """.trimIndent()
    
    val mermaid = """
        graph TD
            A[User Request] --> B{AI Model}
            B -- JSON --> C[Renderer]
            B -- Markdown --> C
            C --> D[Jetpack Compose UI]
    """.trimIndent()

    val tablesSample = """
        # Tables Demo
        
        | Feature | Description | Status |
        |:---|:---|:---:|
        | Markdown | CommonMark + GFM | ✅ |
        | JSON | Custom AI Schema | ✅ |
        | Mermaid | Diagram Support | ✅ |
        | Coil 3 | Image Loading | ✅ |
        
        ### Simple Table
        
        | ID | Name | Score |
        |---|---|---|
        | 1 | Alice | 95 |
        | 2 | Bob | 88 |
        | 3 | Charlie | 92 |
    """.trimIndent()

    val imagesSample = """
        # Images Demo
        
        ### High-Quality Photography
        
        ![Nature](https://images.unsplash.com/photo-1470071459604-3b5ec3a7fe05?auto=format&fit=crop&w=1200&q=80)
        
        ### Abstract AI Art Concept
        
        ![AI Concept](https://images.unsplash.com/photo-1677442136019-21780ecad995?auto=format&fit=crop&w=1200&q=80)
        
        ### City Architecture
        
        ![Cityscape](https://images.unsplash.com/photo-1449824913935-59a10b8d2000?auto=format&fit=crop&w=1200&q=80)
        *Fig 1. Modern city skyline at dusk.*
    """.trimIndent()

    val codeSample = """
        # Code Highlighting Demo
        
        ### Kotlin
        ```kotlin
        data class User(val name: String, val age: Int)
        
        fun main() {
            val user = User("AI", 3)
            println("Hello, ${'$'}{user.name}!")
        }
        ```
        
        ### Python
        ```python
        def greet(name):
            print(f"Hello, {name}!")
            
        if __name__ == "__main__":
            greet("World")
        ```
        
        ### JSON
        ```json
        {
          "status": "success",
          "data": {
            "id": 101,
            "title": "AI Content Renderer"
          }
        }
        ```
    """.trimIndent()

    val customSample = """
        {
          "type": "article",
          "title": "Custom Registry",
          "sections": [
            {
              "type": "paragraph",
              "content": "The following is a custom component registered via AiRegistry:"
            },
            {
              "type": "custom",
              "componentType": "weather",
              "params": {
                "location": "London",
                "temp": "12"
              }
            },
            {
              "type": "custom",
              "componentType": "weather",
              "params": {
                "location": "New York",
                "temp": "22"
              }
            }
          ]
        }
    """.trimIndent()

    val mixedSample = """
        # Mixed Content Report
        
        This report combines **Markdown** and **Structured Components**.
        
        ### System Status
        | Service | Status |
        |---|---|
        | API | Online |
        | Database | Stable |
        
        ```mermaid
        graph LR
            User --> App
            App --> API
            API --> DB
        ```
        
        > "Integration is the key to a seamless experience."
        
        ![Analytics Dashboard](https://images.unsplash.com/photo-1551288049-bebda4e38f71?auto=format&fit=crop&w=1200&q=80)
    """.trimIndent()
}
