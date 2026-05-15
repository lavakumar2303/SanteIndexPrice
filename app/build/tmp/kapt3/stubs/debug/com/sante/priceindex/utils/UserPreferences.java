package com.sante.priceindex.utils;

/**
 * Thin wrapper around SharedPreferences for persisting user settings.
 * NFR-06: All user-entered data survives app restarts.
 * NFR-08: No PII stored.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001$B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR$\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000bR$\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u000bR$\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00158F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001b\u001a\n \u001d*\u0004\u0018\u00010\u001c0\u001cX\u0082\u0004\u00a2\u0006\u0002\n\u0000R$\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u001e8F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#\u00a8\u0006%"}, d2 = {"Lcom/sante/priceindex/utils/UserPreferences;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "v", "", "defaultMarginPercent", "getDefaultMarginPercent", "()F", "setDefaultMarginPercent", "(F)V", "defaultTransportKg", "getDefaultTransportKg", "setDefaultTransportKg", "defaultTransportTotal", "getDefaultTransportTotal", "setDefaultTransportTotal", "defaultWastePercent", "getDefaultWastePercent", "setDefaultWastePercent", "", "lastSyncTime", "getLastSyncTime", "()J", "setLastSyncTime", "(J)V", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "", "priceBoardFontSize", "getPriceBoardFontSize", "()I", "setPriceBoardFontSize", "(I)V", "Companion", "app_debug"})
public final class UserPreferences {
    private final android.content.SharedPreferences prefs = null;
    @org.jetbrains.annotations.NotNull
    private static final java.lang.String KEY_TRANSPORT_TOTAL = "transport_total";
    @org.jetbrains.annotations.NotNull
    private static final java.lang.String KEY_TRANSPORT_KG = "transport_kg";
    @org.jetbrains.annotations.NotNull
    private static final java.lang.String KEY_WASTE = "waste_pct";
    @org.jetbrains.annotations.NotNull
    private static final java.lang.String KEY_MARGIN = "margin_pct";
    @org.jetbrains.annotations.NotNull
    private static final java.lang.String KEY_FONT_SIZE = "board_font_size";
    @org.jetbrains.annotations.NotNull
    private static final java.lang.String KEY_LAST_SYNC = "last_sync";
    @org.jetbrains.annotations.NotNull
    public static final com.sante.priceindex.utils.UserPreferences.Companion Companion = null;
    
    public UserPreferences(@org.jetbrains.annotations.NotNull
    android.content.Context context) {
        super();
    }
    
    public final float getDefaultTransportTotal() {
        return 0.0F;
    }
    
    public final void setDefaultTransportTotal(float v) {
    }
    
    public final float getDefaultTransportKg() {
        return 0.0F;
    }
    
    public final void setDefaultTransportKg(float v) {
    }
    
    public final float getDefaultWastePercent() {
        return 0.0F;
    }
    
    public final void setDefaultWastePercent(float v) {
    }
    
    public final float getDefaultMarginPercent() {
        return 0.0F;
    }
    
    public final void setDefaultMarginPercent(float v) {
    }
    
    public final int getPriceBoardFontSize() {
        return 0;
    }
    
    public final void setPriceBoardFontSize(int v) {
    }
    
    public final long getLastSyncTime() {
        return 0L;
    }
    
    public final void setLastSyncTime(long v) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2 = {"Lcom/sante/priceindex/utils/UserPreferences$Companion;", "", "()V", "KEY_FONT_SIZE", "", "KEY_LAST_SYNC", "KEY_MARGIN", "KEY_TRANSPORT_KG", "KEY_TRANSPORT_TOTAL", "KEY_WASTE", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}