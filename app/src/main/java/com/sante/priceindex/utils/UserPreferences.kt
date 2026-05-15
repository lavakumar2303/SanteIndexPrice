package com.sante.priceindex.utils

import android.content.Context

/**
 * Thin wrapper around SharedPreferences for persisting user settings.
 * NFR-06: All user-entered data survives app restarts.
 * NFR-08: No PII stored.
 */
class UserPreferences(context: Context) {

    private val prefs = context.getSharedPreferences("sante_prefs", Context.MODE_PRIVATE)

    var defaultTransportTotal: Float
        get() = prefs.getFloat(KEY_TRANSPORT_TOTAL, 0f)
        set(v) = prefs.edit().putFloat(KEY_TRANSPORT_TOTAL, v).apply()

    var defaultTransportKg: Float
        get() = prefs.getFloat(KEY_TRANSPORT_KG, 1f)
        set(v) = prefs.edit().putFloat(KEY_TRANSPORT_KG, v).apply()

    var defaultWastePercent: Float
        get() = prefs.getFloat(KEY_WASTE, 10f)
        set(v) = prefs.edit().putFloat(KEY_WASTE, v).apply()

    var defaultMarginPercent: Float
        get() = prefs.getFloat(KEY_MARGIN, 20f)
        set(v) = prefs.edit().putFloat(KEY_MARGIN, v).apply()

    var priceBoardFontSize: Int
        get() = prefs.getInt(KEY_FONT_SIZE, 48)
        set(v) = prefs.edit().putInt(KEY_FONT_SIZE, v).apply()

    var lastSyncTime: Long
        get() = prefs.getLong(KEY_LAST_SYNC, 0L)
        set(v) = prefs.edit().putLong(KEY_LAST_SYNC, v).apply()

    companion object {
        private const val KEY_TRANSPORT_TOTAL = "transport_total"
        private const val KEY_TRANSPORT_KG    = "transport_kg"
        private const val KEY_WASTE           = "waste_pct"
        private const val KEY_MARGIN          = "margin_pct"
        private const val KEY_FONT_SIZE       = "board_font_size"
        private const val KEY_LAST_SYNC       = "last_sync"
    }
}
