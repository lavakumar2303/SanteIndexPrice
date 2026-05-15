package com.sante.priceindex.data.firebase

import androidx.lifecycle.LiveData
import androidx.room.*
import com.sante.priceindex.data.model.Commodity
import com.sante.priceindex.data.model.PriceHistory

@Dao
interface CommodityDao {

    // --- Commodity Queries ---

    @Query("SELECT * FROM commodities ORDER BY isFavourite DESC, name ASC")
    fun getAllCommodities(): LiveData<List<Commodity>>

    @Query("SELECT * FROM commodities WHERE isFavourite = 1 ORDER BY name ASC")
    fun getFavouriteCommodities(): LiveData<List<Commodity>>

    @Query("SELECT * FROM commodities WHERE id = :id LIMIT 1")
    suspend fun getCommodityById(id: String): Commodity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(commodities: List<Commodity>)

    @Update
    suspend fun updateCommodity(commodity: Commodity)

    @Query("UPDATE commodities SET isFavourite = :isFav WHERE id = :id")
    suspend fun setFavourite(id: String, isFav: Boolean)

    // --- Price History Queries ---

    @Query("SELECT * FROM price_history WHERE commodityId = :id ORDER BY date DESC LIMIT 7")
    fun getHistoryForCommodity(id: String): LiveData<List<PriceHistory>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHistory(history: List<PriceHistory>)

    @Query("DELETE FROM price_history WHERE date < :cutoff")
    suspend fun deleteOldHistory(cutoff: Long)
}
