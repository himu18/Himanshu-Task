package com.android.stocksapp.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.android.stocksapp.R
import com.android.stocksapp.data.model.Holding

class HoldingAdapter(private var items: List<Holding>) :
    RecyclerView.Adapter<HoldingAdapter.HoldingViewHolder>() {

    fun submitList(newItems: List<Holding>) {
        items = newItems
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HoldingViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_holding, parent, false)
        return HoldingViewHolder(view)
    }

    override fun onBindViewHolder(holder: HoldingViewHolder, position: Int) {
        val item = items[position]
        holder.symbol.text = item.symbol
        holder.qty.text = holder.itemView.context.getString(R.string.net_qty_s, item.quantity)
        holder.ltp.text = holder.itemView.context.getString(R.string.ltp_rs_amount, item.lastTradedPrice)

        val currentValue = item.lastTradedPrice * item.quantity
        val investment = item.averagePrice * item.quantity
        val pnl = currentValue - investment
        holder.pnl.text = holder.itemView.context.getString(R.string.pnl_rs_amount, pnl)
        val colorRes = if (pnl >= 0) R.color.profit_green else R.color.loss_red
        holder.pnl.setTextColor(ContextCompat.getColor(holder.itemView.context, colorRes))
    }

    override fun getItemCount(): Int = items.size

    class HoldingViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val symbol: TextView = itemView.findViewById(R.id.textSymbol)
        val qty: TextView = itemView.findViewById(R.id.textNetQty)
        val ltp: TextView = itemView.findViewById(R.id.textLtp)
        val pnl: TextView = itemView.findViewById(R.id.textPnl)
    }
}


