package com.kishorramani.aicontentrenderer.library.models

import kotlinx.serialization.json.Json

val AiJson = Json {
    ignoreUnknownKeys = true
    isLenient = true
    encodeDefaults = true
    prettyPrint = true
    coerceInputValues = true
}
