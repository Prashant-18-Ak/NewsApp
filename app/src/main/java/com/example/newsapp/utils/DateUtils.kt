package com.example.newsapp.utils

import java.text.SimpleDateFormat
import java.util.Locale
import java.util.TimeZone

object DateUtils {

    fun formatPublishedDate(date: String?): String {

        if (date.isNullOrBlank()) {
            return "Date unavailable"
        }

        return try {

            val inputFormat = SimpleDateFormat(
                "yyyy-MM-dd'T'HH:mm:ss'Z'",
                Locale.getDefault()
            )

            inputFormat.timeZone = TimeZone.getTimeZone("UTC")

            val outputFormat = SimpleDateFormat(
                "dd MMM yyyy, h:mm a",
                Locale.getDefault()
            )

            val parsedDate = inputFormat.parse(date)

            if (parsedDate != null) {
                outputFormat.format(parsedDate)
            } else {
                date
            }

        } catch (e: Exception) {
            date
        }
    }
}