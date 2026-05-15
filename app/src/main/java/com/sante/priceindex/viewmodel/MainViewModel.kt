package com.sante.priceindex.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.sante.priceindex.data.model.Commodity
import com.sante.priceindex.data.model.PriceHistory
import com.sante.priceindex.data.model.RrpResult
import com.sante.priceindex.data.repository.CommodityRepository
import com.sante.priceindex.utils.PricingEngine
import com.sante.priceindex.utils.UserPreferences
import kotlinx.coroutines.launch

/**
 * Shared ViewModel — scoped to the Activity, so all fragments share state.
 * NFR-10: MVVM pattern; no business logic in UI layer.
 */
class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = CommodityRepository(application)
    val prefs = UserPreferences(application)

    // --- Commodity Data ---
    val allCommodities: LiveData<List<Commodity>> = repository.getAllCommodities()
    val favourites: LiveData<List<Commodity>> = repository.getFavourites()

    // --- Selected commodity for calculator ---
    private val _selectedCommodity = MutableLiveData<Commodity?>()
    val selectedCommodity: LiveData<Commodity?> = _selectedCommodity

    // --- RRP Result ---
    private val _rrpResult = MutableLiveData<RrpResult?>()
    val rrpResult: LiveData<RrpResult?> = _rrpResult

    // --- Calculator inputs (bound to sliders / fields) ---
    var transportTotal: Double = prefs.defaultTransportTotal.toDouble()
    var transportKg: Double = prefs.defaultTransportKg.toDouble()
    var wastePercent: Double = prefs.defaultWastePercent.toDouble()
    var marginPercent: Double = prefs.defaultMarginPercent.toDouble()

    // --- Profit Summary ---
    private val _profitSummary = MutableLiveData<Triple<Double, Double, Double>?>()
    val profitSummary: LiveData<Triple<Double, Double, Double>?> = _profitSummary

    init {
        syncPrices()
    }

    fun syncPrices() {
        repository.syncFromFirebase()
        prefs.lastSyncTime = System.currentTimeMillis()
    }

    fun selectCommodity(commodity: Commodity) {
        _selectedCommodity.value = commodity
        recalculate()
    }

    fun recalculate() {
        val commodity = _selectedCommodity.value ?: return
        val result = PricingEngine.calculate(
            commodity = commodity,
            transportTotal = transportTotal,
            transportKg = transportKg,
            wastePercent = wastePercent,
            marginPercent = marginPercent
        )
        _rrpResult.value = result
        // Persist defaults
        prefs.defaultTransportTotal = transportTotal.toFloat()
        prefs.defaultTransportKg = transportKg.toFloat()
        prefs.defaultWastePercent = wastePercent.toFloat()
        prefs.defaultMarginPercent = marginPercent.toFloat()
    }

    fun calculateProfitSummary(unitsSold: Double) {
        val rrp = _rrpResult.value ?: return
        _profitSummary.value = PricingEngine.profitSummary(rrp, unitsSold)
    }

    fun toggleFavourite(commodity: Commodity) {
        viewModelScope.launch { repository.toggleFavourite(commodity) }
    }

    fun getPriceHistory(commodityId: String): LiveData<List<PriceHistory>> =
        repository.getPriceHistory(commodityId)
}
