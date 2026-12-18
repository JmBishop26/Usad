package dev.jmbishop.usad.core.common.util

fun validateStringToLongValues(
    value: String,
    fieldName: String = "This value",
    required: Boolean = true,
    mustBeGreaterThanZero: Boolean = false
): String? {
    val number = value.toLongOrNull()

    return when {
        required && value.isBlank() -> "$fieldName is required"
        number == null -> "$fieldName must be a valid number"
        mustBeGreaterThanZero && number <= 0L ->
            "$fieldName must be greater than 0"

        else -> null
    }
}

fun validateString(
    value: String,
    required: Boolean = false,
    fieldName: String = "This value",
    maxLength: Int = 50,
): String? {
    val text = value.trim()

    return when {
        required && text.isBlank() -> "$fieldName is required"
        text.isNotBlank() && text.length > maxLength ->
            "Maximum $maxLength characters allowed"

        else -> null
    }
}