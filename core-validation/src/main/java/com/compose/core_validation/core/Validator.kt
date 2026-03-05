package com.compose.core_validation.core

interface Validator {

    fun validate(value: String): ValidationResult

}