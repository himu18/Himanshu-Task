package com.android.stocksapp.util

import com.android.stocksapp.data.model.Holding
import com.android.stocksapp.data.model.PortfolioSummary

object PortfolioCalculator {
    fun calculateSummary(holdings: List<Holding>): PortfolioSummary {
        val totalCurrentValue = holdings.sumOf { it.lastTradedPrice * it.quantity }
        val totalInvestment = holdings.sumOf { it.averagePrice * it.quantity }
        val totalPnL = totalCurrentValue - totalInvestment
        val todaysPnL = holdings.sumOf { (it.lastTradedPrice - it.previousClosePrice) * it.quantity }
        return PortfolioSummary(totalCurrentValue, totalInvestment, totalPnL, todaysPnL)
    }
}



