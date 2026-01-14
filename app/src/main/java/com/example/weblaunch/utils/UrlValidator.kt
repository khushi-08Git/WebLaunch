package com.example.weblaunch.utils

import android.util.Patterns

object UrlValidator {

    fun validate(input: String): ValidationResult {
        val trimmed = input.trim()

        if (trimmed.isEmpty()) {
            return ValidationResult.Error("URL cannot be empty")
        }

        val finalUrl = if (
            !trimmed.startsWith("http://") &&
            !trimmed.startsWith("https://")
        ) {
            "https://$trimmed"
        } else {
            trimmed
        }

        if (!Patterns.WEB_URL.matcher(finalUrl).matches()) {
            return ValidationResult.Error("Please enter a valid URL")
        }

        return ValidationResult.Success(finalUrl)
    }
}

sealed class ValidationResult {
    data class Success(val url: String) : ValidationResult()
    data class Error(val message: String) : ValidationResult()
}