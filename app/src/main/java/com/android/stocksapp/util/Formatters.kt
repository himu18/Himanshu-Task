package com.android.stocksapp.util

import java.text.NumberFormat
import java.util.Locale

object Formatters {
    private val currencyFormat: NumberFormat = NumberFormat.getCurrencyInstance(Locale("en", "IN"))

    fun formatCurrency(amount: Double): String {
        return currencyFormat.format(amount)
    }
}



