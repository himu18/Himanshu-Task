package com.android.stocksapp

import com.android.stocksapp.data.model.Holding
import com.android.stocksapp.util.PortfolioCalculator
import org.junit.Assert.assertEquals
import org.junit.Test

class PortfolioCalculatorTest {

    @Test
    fun `calculates totals correctly for sample holdings`() {
        val holdings = listOf(
            Holding(
                symbol = "A",
                averagePrice = 100.0,
                quantity = 10,
                lastTradedPrice = 110.0,
                previousClosePrice = 108.0
            ),
            Holding(
                symbol = "B",
                averagePrice = 200.0,
                quantity = 5,
                lastTradedPrice = 190.0,
                previousClosePrice = 195.0
            )
        )

        val summary = PortfolioCalculator.calculateSummary(holdings)

        assertEquals(110.0 * 10 + 190.0 * 5, summary.totalCurrentValue, 0.0001)
        assertEquals(100.0 * 10 + 200.0 * 5, summary.totalInvestment, 0.0001)
        assertEquals(summary.totalCurrentValue - summary.totalInvestment, summary.totalPnL, 0.0001)
        assertEquals((110.0 - 108.0) * 10 + (190.0 - 195.0) * 5, summary.todaysPnL, 0.0001)
    }
}



