package com.compose.core_validation.patterns

object RegexPatterns {

    val EMAIL =
        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$".toRegex()

    val PHONE =
        "^[0-9]{10}$".toRegex()

    val PASSWORD =
        "^(?=.*[A-Z])(?=.*[0-9]).{8,}$".toRegex()

}