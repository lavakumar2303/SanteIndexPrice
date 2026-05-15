package com.sante.priceindex.data.model

/**
 * Holds the result of the cost-plus RRP calculation.
 * Formula: RRP = (MandiPrice + Transport/kg) × (1 + Waste%) × (1 + Margin%)
 */
data class RrpResult(
    val commodity: Commodity,
    val transportCostPerKg: Double,
    val wastePercent: Double,
    val marginPercent: Double,
    val rrpPerKg: Double,
    val grossRevenuePerKg: Double,
    val netProfitPerKg: Double
)
