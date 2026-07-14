package com.example.newsapp.utils

import androidx.core.text.HtmlCompat

object TextUtils {

    fun cleanArticleText(text: String?): String {

        if (text.isNullOrBlank()) {
            return "Content unavailable"
        }

        val withoutTruncationMarker = text.replace(
            Regex("\\[\\+\\d+ chars]"),
            ""
        )

        val plainText = HtmlCompat.fromHtml(
            withoutTruncationMarker,
            HtmlCompat.FROM_HTML_MODE_LEGACY
        ).toString()

        return plainText.trim()
    }
}