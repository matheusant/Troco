package com.heracles.troco.components

fun Long.formatMoney(): String {
    if (this == 0L) return "R$ 0,00"

    val value = this.toString().padStart(3, '0')

    val cents = value.takeLast(2)
    val integer = value.dropLast(2)

    val formattedInteger = integer
        .reversed()
        .chunked(3)
        .joinToString(".")
        .reversed()

    return "R$ $formattedInteger,$cents"
}

fun Long.roundToNearestFive(): Long {
    val multipleOfFive = 500L // R$ 5,00 em centavos
    val rounded = ((this + multipleOfFive / 2) / multipleOfFive) * multipleOfFive
    return rounded.coerceAtLeast(100L)
}