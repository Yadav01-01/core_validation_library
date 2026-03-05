package com.compose.core_validation.validators

import com.compose.core_validation.core.ValidationResult
import com.compose.core_validation.core.Validator
import com.compose.core_validation.patterns.RegexPatterns

class PhoneValidator : Validator {

    override fun validate(value: String): ValidationResult {

        if (RegexPatterns.PHONE.matches(value))
            return ValidationResult.Success

        return ValidationResult.Error("Invalid phone number")

    }
}