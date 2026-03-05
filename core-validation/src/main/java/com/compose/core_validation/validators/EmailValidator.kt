package com.compose.core_validation.validators

import com.compose.core_validation.core.ValidationResult
import com.compose.core_validation.core.Validator
import com.compose.core_validation.patterns.RegexPatterns

class EmailValidator : Validator {

    override fun validate(value: String): ValidationResult {

        if (value.isBlank())
            return ValidationResult.Error("Email cannot be empty")

        return if (RegexPatterns.EMAIL.matches(value))
            ValidationResult.Success
        else
            ValidationResult.Error("Invalid email address")
    }

}