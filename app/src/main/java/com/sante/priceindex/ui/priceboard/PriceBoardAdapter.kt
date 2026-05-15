package com.sante.priceindex.ui.priceboard

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.sante.priceindex.data.model.Commodity
import com.sante.priceindex.databinding.ItemPriceBoardBinding

/**
 * Adapter for the full-screen price board.
 * FR-06: Supports runtime font-size adjustment.
 * NFR-03: Minimum 16sp; default 48sp for stall display.
 */
class PriceBoardAdapter(private var fontSize: Float = 48f) :
    ListAdapter<Commodity, PriceBoardAdapter.ViewHolder>(DiffCallback) {

    inner class ViewHolder(private val binding: ItemPriceBoardBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(commodity: Commodity, fontSize: Float) {
            binding.textBoardName.text = commodity.name
            // Show RRP if calculated, otherwise Mandi price as fallback
            binding.textBoardPrice.text = "₹${commodity.mandiPricePerKg}/kg"
            binding.textBoardName.textSize = fontSize
            binding.textBoardPrice.textSize = fontSize
        }
    }

    fun adjustFontSize(delta: Float) {
        fontSize = (fontSize + delta).coerceIn(24f, 120f)
        notifyItemRangeChanged(0, itemCount)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemPriceBoardBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position), fontSize)
    }

    companion object DiffCallback : DiffUtil.ItemCallback<Commodity>() {
        override fun areItemsTheSame(a: Commodity, b: Commodity) = a.id == b.id
        override fun areContentsTheSame(a: Commodity, b: Commodity) = a == b
    }
}
