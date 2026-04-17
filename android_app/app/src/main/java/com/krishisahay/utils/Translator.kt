package com.krishisahay.utils

object Translator {
    fun getLanguageCode(languageName: String): String {
        return when (languageName) {
            "Hindi" -> "hi"
            "Telugu" -> "te"
            "Marathi" -> "mr"
            else -> "en"
        }
    }
}
