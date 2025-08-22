package com.android.stocksapp

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.android.stocksapp.databinding.ActivityMainBinding
import com.android.stocksapp.ui.PortfolioViewModel
import com.android.stocksapp.ui.adapter.HoldingAdapter

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val viewModel: PortfolioViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        val adapter = HoldingAdapter(emptyList())
        binding.recyclerHoldings.layoutManager = LinearLayoutManager(this)
        binding.recyclerHoldings.adapter = adapter

        viewModel.holdings.observe(this) { list ->
            adapter.submitList(list)
        }
        viewModel.summary.observe(this) { s ->
            val colorRes = if (s.totalPnL >= 0) R.color.profit_green else R.color.loss_red
            val color = ContextCompat.getColor(this, colorRes)

            binding.textBottomCurrent.text = getString(R.string.rs_amount, s.totalCurrentValue)
            binding.textBottomInvestment.text = getString(R.string.rs_amount, s.totalInvestment)
            binding.textBottomTodays.text = getString(R.string.rs_amount, s.todaysPnL)
            binding.textBottomPnl.text = getString(R.string.rs_amount, s.totalPnL)
            binding.textBottomPnl.setTextColor(color)
        }

        viewModel.load()

        binding.bottomSummaryHeader.setOnClickListener {
            val isVisible = binding.bottomSummaryContent.visibility == android.view.View.VISIBLE
            binding.bottomSummaryContent.visibility =
                if (isVisible) android.view.View.GONE else android.view.View.VISIBLE
        }
    }
}