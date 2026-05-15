package com.sante.priceindex.ui.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.sante.priceindex.R
import com.sante.priceindex.data.model.Commodity
import com.sante.priceindex.data.model.PriceTrend
import com.sante.priceindex.databinding.ItemCommodityBinding

/**
 * RecyclerView adapter for Price Watch home screen.
 * NFR-03: Minimum 16sp font for outdoor readability.
 */
class CommodityAdapter(
    private val onItemClick: (Commodity) -> Unit,
    private val onFavouriteClick: (Commodity) -> Unit
) : ListAdapter<Commodity, CommodityAdapter.ViewHolder>(DiffCallback) {

    inner class ViewHolder(private val binding: ItemCommodityBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(commodity: Commodity) {
            binding.textCommodityName.text = commodity.name
            binding.textMandiPrice.text = "₹${commodity.mandiPricePerKg}/kg"

            // FR-07: Trend indicator
            val (icon, color) = when (commodity.trend) {
                PriceTrend.RISING  -> Pair(R.drawable.ic_trend_up,   R.color.trend_rising)
                PriceTrend.FALLING -> Pair(R.drawable.ic_trend_down, R.color.trend_falling)
                PriceTrend.STABLE  -> Pair(R.drawable.ic_trend_stable, R.color.trend_stable)
            }
            binding.imageTrend.setImageResource(icon)
            binding.imageTrend.setColorFilter(
                ContextCompat.getColor(binding.root.context, color)
            )
            binding.textTrend.text = commodity.trend.name
            binding.textTrend.setTextColor(ContextCompat.getColor(binding.root.context, color))

            // Favourite toggle (FR-10)
            binding.btnFavourite.setImageResource(
                if (commodity.isFavourite) R.drawable.ic_star_filled else R.drawable.ic_star_outline
            )
            binding.btnFavourite.setOnClickListener { onFavouriteClick(commodity) }
            binding.root.setOnClickListener { onItemClick(commodity) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemCommodityBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    companion object DiffCallback : DiffUtil.ItemCallback<Commodity>() {
        override fun areItemsTheSame(a: Commodity, b: Commodity) = a.id == b.id
        override fun areContentsTheSame(a: Commodity, b: Commodity) = a == b
    }
}
