package com.sante.priceindex.data.repository

import android.content.Context
import android.util.Log
import androidx.lifecycle.LiveData
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.sante.priceindex.data.firebase.AppDatabase
import com.sante.priceindex.data.model.Commodity
import com.sante.priceindex.data.model.PriceTrend
import com.sante.priceindex.data.model.PriceHistory
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.json.JSONObject

class CommodityRepository(private val context: Context) {

    private val db = AppDatabase.getInstance(context)
    private val dao = db.commodityDao()
    private val firebaseRef = FirebaseDatabase.getInstance().getReference("commodities")
    private val scope = CoroutineScope(Dispatchers.IO)

    fun getAllCommodities(): LiveData<List<Commodity>> = dao.getAllCommodities()
    fun getFavourites(): LiveData<List<Commodity>> = dao.getFavouriteCommodities()
    fun getPriceHistory(commodityId: String): LiveData<List<PriceHistory>> = dao.getHistoryForCommodity(commodityId)

    fun syncFromFirebase() {
        firebaseRef.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if (!snapshot.exists()) {
                    Log.w("Repository", "Firebase node empty, loading local fallback")
                    loadLocalFallback()
                    return
                }
                
                val commodities = mutableListOf<Commodity>()
                for (child in snapshot.children) {
                    try {
                        val id = child.key ?: continue
                        val name = child.child("name").getValue(String::class.java) ?: continue
                        val price = child.child("mandiPricePerKg").getValue(Double::class.java) ?: 0.0
                        val prevPrice = child.child("previousPrice").getValue(Double::class.java) ?: price
                        val trend = when {
                            price > prevPrice * 1.02 -> PriceTrend.RISING
                            price < prevPrice * 0.98 -> PriceTrend.FALLING
                            else -> PriceTrend.STABLE
                        }
                        commodities.add(Commodity(id, name, price, previousPrice = prevPrice, trend = trend))
                    } catch (e: Exception) {
                        Log.e("Repository", "Parse error", e)
                    }
                }
                saveToDb(commodities)
            }

            override fun onCancelled(error: DatabaseError) {
                Log.e("Repository", "Firebase sync failed: ${error.message}. Loading fallback.")
                loadLocalFallback()
            }
        })
    }

    private fun loadLocalFallback() {
        scope.launch {
            try {
                val jsonString = context.assets.open("firebase_mock_data.json").bufferedReader().use { it.readText() }
                val root = JSONObject(jsonString)
                val commoditiesJson = root.getJSONObject("commodities")
                val list = mutableListOf<Commodity>()
                
                commoditiesJson.keys().forEach { key ->
                    val obj = commoditiesJson.getJSONObject(key)
                    list.add(Commodity(
                        id = key,
                        name = obj.getString("name"),
                        mandiPricePerKg = obj.getDouble("mandiPricePerKg"),
                        previousPrice = obj.optDouble("previousPrice", obj.getDouble("mandiPricePerKg")),
                        trend = PriceTrend.STABLE
                    ))
                }
                saveToDb(list)
            } catch (e: Exception) {
                Log.e("Repository", "Fallback load failed", e)
            }
        }
    }

    private fun saveToDb(commodities: List<Commodity>) {
        scope.launch {
            if (commodities.isNotEmpty()) {
                dao.insertAll(commodities)
                val now = System.currentTimeMillis()
                val history = commodities.map { PriceHistory(commodityId = it.id, price = it.mandiPricePerKg, date = now) }
                dao.insertHistory(history)
            }
        }
    }

    suspend fun toggleFavourite(commodity: Commodity) = dao.setFavourite(commodity.id, !commodity.isFavourite)
}
