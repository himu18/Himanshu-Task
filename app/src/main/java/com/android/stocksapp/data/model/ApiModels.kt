package com.android.stocksapp.data.model

import com.google.gson.annotations.SerializedName

data class ApiResponse(
    @SerializedName("data") val data: HoldingsPayload?
)

data class HoldingsPayload(
    @SerializedName("userHolding") val userHolding: List<Holding> = emptyList()
)

data class Holding(
    @SerializedName("symbol") val symbol: String = "",
    @SerializedName(value = "avgPrice", alternate = ["avg_price"]) val averagePrice: Double = 0.0,
    @SerializedName("quantity") val quantity: Int = 0,
    @SerializedName(
        value = "ltp",
        alternate = ["last_traded_price", "lastPrice"]
    ) val lastTradedPrice: Double = 0.0,
    @SerializedName(
        value = "close",
        alternate = ["previous_close"]
    ) val previousClosePrice: Double = 0.0
)

data class PortfolioSummary(
    val totalCurrentValue: Double,
    val totalInvestment: Double,
    val totalPnL: Double,
    val todaysPnL: Double
)



