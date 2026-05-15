package com.sante.priceindex.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Stores historical price data per commodity for 7-day trend charts.
 */
@Entity(tableName = "price_history")
data class PriceHistory(
    @PrimaryKey(autoGenerate = true) val historyId: Int = 0,
    val commodityId: String,
    val price: Double,
    val date: Long  // Epoch milliseconds
)
