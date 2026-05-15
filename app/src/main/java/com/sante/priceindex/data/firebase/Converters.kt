package com.sante.priceindex.data.firebase

import androidx.room.TypeConverter
import com.sante.priceindex.data.model.PriceTrend

class Converters {
    @TypeConverter
    fun fromPriceTrend(value: PriceTrend): String {
        return value.name
    }

    @TypeConverter
    fun toPriceTrend(value: String): PriceTrend {
        return try {
            PriceTrend.valueOf(value)
        } catch (e: Exception) {
            PriceTrend.STABLE
        }
    }
}
