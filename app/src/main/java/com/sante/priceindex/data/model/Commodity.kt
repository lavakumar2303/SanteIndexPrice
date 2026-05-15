package com.sante.priceindex.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Commodity model representing a single market item with its Mandi price and trend.
 */
@Entity(tableName = "commodities")
data class Commodity(
    @PrimaryKey val id: String,
    val name: String,
    val mandiPricePerKg: Double,       // Wholesale Mandi price in INR/kg
    val unit: String = "kg",
    val trend: PriceTrend = PriceTrend.STABLE,
    val previousPrice: Double = 0.0,   // Previous day price for delta calculation
    val isFavourite: Boolean = false,
    val lastUpdated: Long = System.currentTimeMillis()
)

enum class PriceTrend {
    RISING,
    STABLE,
    FALLING
}
