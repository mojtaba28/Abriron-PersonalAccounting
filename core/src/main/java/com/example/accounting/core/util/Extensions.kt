package com.example.accounting.core.util

import java.text.NumberFormat
import java.util.Locale

fun Double.toCurrencyString(): String {
    val format = NumberFormat.getCurrencyInstance(Locale("fa", "IR"))
    return format.format(this)
}
