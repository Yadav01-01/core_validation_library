package com.compose.core_validation.validators

import com.compose.core_validation.core.ValidationResult
import com.compose.core_validation.core.Validator
import com.compose.core_validation.patterns.RegexPatterns

class PasswordValidator : Validator {

    override fun validate(value: String): ValidationResult {

        if (value.isBlank())
            return ValidationResult.Error("Password required")

        return if (RegexPatterns.PASSWORD.matches(value))
            ValidationResult.Success
        else
            ValidationResult.Error(
                "Password must contain 8 characters, 1 uppercase and 1 number"
            )
    }
}