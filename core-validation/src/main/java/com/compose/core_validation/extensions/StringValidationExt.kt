package com.compose.core_validation.extensions

import com.compose.core_validation.patterns.RegexPatterns

fun String.isValidEmail(): Boolean {
    return RegexPatterns.EMAIL.matches(this)
}

fun String.isValidPhone(): Boolean {
    return RegexPatterns.PHONE.matches(this)
}

fun String.isValidPassword(): Boolean {
    return RegexPatterns.PASSWORD.matches(this)
}