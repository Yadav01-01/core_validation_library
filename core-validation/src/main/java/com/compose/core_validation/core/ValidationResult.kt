package com.compose.core_validation.core

sealed class ValidationResult {

    object Success : ValidationResult()

    data class Error(
        val message: String
    ) : ValidationResult()

}