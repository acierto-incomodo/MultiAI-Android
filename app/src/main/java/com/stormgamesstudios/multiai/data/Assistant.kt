package com.stormgamesstudios.multiai.data

data class Assistant(
    val id: String,
    val name: String,
    val descriptionES: String,
    val descriptionEN: String,
    val url: String,
    val icon: String,
    val blocked: Boolean = false
)

object Assistants {

    val list = listOf(

        Assistant(
            id = "cardinal",
            name = "CardinalAI",
            descriptionES = "Asistente de IA especializado en conversaciones naturales y resolución de problemas complejos.",
            descriptionEN = "AI assistant specialized in natural conversations and complex problem-solving.",
            url = "https://cardinal-ai-web.vercel.app/",
            icon = "C",
            blocked = true
        ),

        Assistant(
            id = "chatgpt",
            name = "ChatGPT",
            descriptionES = "El asistente de IA más popular de OpenAI, perfecto para conversaciones y tareas creativas.",
            descriptionEN = "The most popular AI assistant from OpenAI, perfect for creative conversations and tasks.",
            url = "https://chatgpt.com/",
            icon = "G"
        ),

        Assistant(
            id = "claude",
            name = "Claude",
            descriptionES = "Asistente de Anthropic enfocado en conversaciones seguras y éticas.",
            descriptionEN = "Anthropic's assistant focused on safe and ethical conversations.",
            url = "https://claude.ai/",
            icon = "A"
        ),

        Assistant(
            id = "copilot",
            name = "Copilot",
            descriptionES = "Asistente de Microsoft integrado con Bing, ideal para búsquedas y productividad.",
            descriptionEN = "Microsoft's assistant integrated with Bing, ideal for search and productivity.",
            url = "https://copilot.microsoft.com/",
            icon = "M"
        ),

        Assistant(
            id = "deepseek",
            name = "Deepseek",
            descriptionES = "Modelo de IA avanzado con capacidades de razonamiento y resolución de problemas.",
            descriptionEN = "Advanced AI model with reasoning and problem-solving capabilities.",
            url = "https://chat.deepseek.com/",
            icon = "D"
        ),

        Assistant(
            id = "gemini",
            name = "Gemini",
            descriptionES = "Modelo multimodal de Google que entiende texto, imágenes y audio.",
            descriptionEN = "Google's multimodal model that understands text, images and audio.",
            url = "https://gemini.google.com/",
            icon = "G"
        ),

        Assistant(
            id = "grok",
            name = "Grok",
            descriptionES = "IA de xAI con acceso a información en tiempo real y un toque de humor.",
            descriptionEN = "xAI's AI with real-time information access and a touch of humor.",
            url = "https://grok.com/",
            icon = "X"
        ),

        Assistant(
            id = "kimi",
            name = "Kimi",
            descriptionES = "Asistente de IA de Moonshot AI para conversar y resolver tareas.",
            descriptionEN = "Moonshot AI assistant for conversations and task solving.",
            url = "https://www.kimi.ai/",
            icon = "K"
        ),

        Assistant(
            id = "mistral",
            name = "Mistral AI",
            descriptionES = "Modelos de IA de código abierto eficientes y de alto rendimiento.",
            descriptionEN = "Efficient and high-performance open-source AI models.",
            url = "https://chat.mistral.ai/",
            icon = "M"
        ),

        Assistant(
            id = "notebooklm",
            name = "NotebookLM",
            descriptionES = "Asistente de investigación y toma de notas de Google impulsado por IA.",
            descriptionEN = "Google's AI-powered research and note-taking assistant.",
            url = "https://notebooklm.google.com/",
            icon = "N"
        ),

        Assistant(
            id = "perplexity",
            name = "Perplexity AI",
            descriptionES = "Motor de búsqueda conversacional que proporciona respuestas con fuentes citadas.",
            descriptionEN = "Conversational search engine that provides answers with cited sources.",
            url = "https://www.perplexity.ai/",
            icon = "P"
        )
    )
}