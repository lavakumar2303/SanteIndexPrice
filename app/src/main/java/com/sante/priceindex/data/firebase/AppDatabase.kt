package com.sante.priceindex.data.firebase

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.sante.priceindex.data.model.Commodity
import com.sante.priceindex.data.model.PriceHistory

/**
 * Room database providing offline cache for commodity prices and history.
 * NFR-02: Enables 24-hour offline operation.
 */
@Database(
    entities = [Commodity::class, PriceHistory::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {

    abstract fun commodityDao(): CommodityDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "sante_price_db"
                )
                .fallbackToDestructiveMigration()
                .build()
                .also { INSTANCE = it }
            }
        }
    }
}
