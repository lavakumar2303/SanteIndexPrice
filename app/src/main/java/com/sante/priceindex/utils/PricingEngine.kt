package com.sante.priceindex.utils

import com.sante.priceindex.data.model.Commodity
import com.sante.priceindex.data.model.RrpResult
import kotlin.math.round

/**
 * Pure Kotlin pricing engine implementing the cost-plus RRP algorithm.
 *
 * Formula (FR-03):
 *   RRP = (MandiPrice + TransportPerKg) × (1 + WasteFraction) × (1 + MarginFraction)
 *
 * No Android dependencies — easily unit-testable.
 */
object PricingEngine {

    /**
     * Calculate the Recommended Retail Price.
     *
     * @param commodity      The commodity with its Mandi price.
     * @param transportTotal Total transport cost in INR for the trip.
     * @param transportKg    Total kg purchased (to derive per-kg cost).
     * @param wastePercent   Spoilage/waste as a percentage (e.g. 10.0 = 10%).
     * @param marginPercent  Desired profit margin as a percentage (e.g. 20.0 = 20%).
     */
    fun calculate(
        commodity: Commodity,
        transportTotal: Double,
        transportKg: Double,
        wastePercent: Double,
        marginPercent: Double
    ): RrpResult {
        val transportPerKg = if (transportKg > 0) transportTotal / transportKg else 0.0
        val baseCost = commodity.mandiPricePerKg + transportPerKg
        val afterWaste = baseCost * (1 + wastePercent / 100.0)
        val rrp = afterWaste * (1 + marginPercent / 100.0)
        val netProfitPerKg = rrp - baseCost

        return RrpResult(
            commodity = commodity,
            transportCostPerKg = transportPerKg,
            wastePercent = wastePercent,
            marginPercent = marginPercent,
            rrpPerKg = round2(rrp),
            grossRevenuePerKg = round2(rrp),
            netProfitPerKg = round2(netProfitPerKg)
        )
    }

    /**
     * Calculate end-of-day profit summary (FR-09).
     *
     * @param rrpResult   The RRP result for the commodity.
     * @param unitsSold   Kg sold during the market day.
     * @return Triple of (grossRevenue, totalCost, netProfit)
     */
    fun profitSummary(rrpResult: RrpResult, unitsSold: Double): Triple<Double, Double, Double> {
        val grossRevenue = round2(rrpResult.rrpPerKg * unitsSold)
        val totalCost = round2(
            (rrpResult.commodity.mandiPricePerKg + rrpResult.transportCostPerKg) * unitsSold
        )
        val netProfit = round2(grossRevenue - totalCost)
        return Triple(grossRevenue, totalCost, netProfit)
    }

    private fun round2(value: Double): Double = (round(value * 100.0)) / 100.0
}
