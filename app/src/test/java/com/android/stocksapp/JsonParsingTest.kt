package com.android.stocksapp

import com.android.stocksapp.data.model.ApiResponse
import com.google.gson.Gson
import org.junit.Assert.assertEquals
import org.junit.Test

class JsonParsingTest {
    @Test
    fun `parses api response structure`() {
        val json = """
            {"data": {"userHolding": [
              {"symbol":"ABC","avgPrice":100.0,"quantity":2,"ltp":120.0,"close":119.0}
            ]}}
        """.trimIndent()
        val parsed = Gson().fromJson(json, ApiResponse::class.java)
        val holding = parsed.data!!.userHolding.first()
        assertEquals("ABC", holding.symbol)
        assertEquals(2, holding.quantity)
        assertEquals(100.0, holding.averagePrice, 0.0)
        assertEquals(120.0, holding.lastTradedPrice, 0.0)
        assertEquals(119.0, holding.previousClosePrice, 0.0)
    }
}



