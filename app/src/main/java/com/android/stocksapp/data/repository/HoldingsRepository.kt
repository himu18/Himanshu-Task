package com.android.stocksapp.data.repository

import android.content.Context
import com.android.stocksapp.data.model.Holding
import com.android.stocksapp.data.remote.RetrofitClient
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class HoldingsRepository(private val context: Context) {
    suspend fun fetchHoldings(): List<Holding> = withContext(Dispatchers.IO) {
        try {
            val response = RetrofitClient.api.fetchHoldings()
            response.data?.userHolding ?: emptyList()
        } catch (e: Exception) {
            // Fallback to bundled asset for offline/demo use
            loadFromAsset()
        }
    }

    private fun loadFromAsset(): List<Holding> {
        return try {
            val inputStream = context.assets.open("holdings.json")
            val json = inputStream.bufferedReader().use { it.readText() }
            val type = object : TypeToken<Map<String, Any>>() {}.type
            val map: Map<String, Any> = Gson().fromJson(json, type)
            val data = map["data"] as? Map<*, *> ?: return emptyList()
            val list = data["userHolding"] as? List<*> ?: return emptyList()
            val listJson = Gson().toJson(list)
            val holdingsType = object : TypeToken<List<Holding>>() {}.type
            Gson().fromJson(listJson, holdingsType)
        } catch (_: Exception) {
            emptyList()
        }
    }
}



