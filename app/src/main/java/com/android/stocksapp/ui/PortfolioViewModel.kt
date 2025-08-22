package com.android.stocksapp.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.android.stocksapp.data.model.Holding
import com.android.stocksapp.data.model.PortfolioSummary
import com.android.stocksapp.util.PortfolioCalculator
import com.android.stocksapp.data.repository.HoldingsRepository
import kotlinx.coroutines.launch

class PortfolioViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = HoldingsRepository(application)

    private val _holdings = MutableLiveData<List<Holding>>()
    val holdings: LiveData<List<Holding>> = _holdings

    private val _summary = MutableLiveData<PortfolioSummary>()
    val summary: LiveData<PortfolioSummary> = _summary

    fun load() {
        viewModelScope.launch {
            val list = repository.fetchHoldings()
            _holdings.value = list
            _summary.value = PortfolioCalculator.calculateSummary(list)
        }
    }

}


