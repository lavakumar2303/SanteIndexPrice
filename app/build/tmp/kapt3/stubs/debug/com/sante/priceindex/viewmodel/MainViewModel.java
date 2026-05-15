package com.sante.priceindex.viewmodel;

/**
 * Shared ViewModel — scoped to the Activity, so all fragments share state.
 * NFR-10: MVVM pattern; no business logic in UI layer.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\bJ\u001a\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002020\u000f0\u000e2\u0006\u00103\u001a\u000204J\u0006\u00105\u001a\u00020/J\u000e\u00106\u001a\u00020/2\u0006\u00107\u001a\u00020\fJ\u0006\u00108\u001a\u00020/J\u000e\u00109\u001a\u00020/2\u0006\u00107\u001a\u00020\fR(\u0010\u0005\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000f0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000f0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0014\u001a\u00020\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u001a\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR+\u0010\u001d\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0011R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0011R\u0019\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0011R\u001a\u0010%\u001a\u00020\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0016\"\u0004\b\'\u0010\u0018R\u001a\u0010(\u001a\u00020\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0016\"\u0004\b*\u0010\u0018R\u001a\u0010+\u001a\u00020\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0016\"\u0004\b-\u0010\u0018\u00a8\u0006:"}, d2 = {"Lcom/sante/priceindex/viewmodel/MainViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "_profitSummary", "Landroidx/lifecycle/MutableLiveData;", "Lkotlin/Triple;", "", "_rrpResult", "Lcom/sante/priceindex/data/model/RrpResult;", "_selectedCommodity", "Lcom/sante/priceindex/data/model/Commodity;", "allCommodities", "Landroidx/lifecycle/LiveData;", "", "getAllCommodities", "()Landroidx/lifecycle/LiveData;", "favourites", "getFavourites", "marginPercent", "getMarginPercent", "()D", "setMarginPercent", "(D)V", "prefs", "Lcom/sante/priceindex/utils/UserPreferences;", "getPrefs", "()Lcom/sante/priceindex/utils/UserPreferences;", "profitSummary", "getProfitSummary", "repository", "Lcom/sante/priceindex/data/repository/CommodityRepository;", "rrpResult", "getRrpResult", "selectedCommodity", "getSelectedCommodity", "transportKg", "getTransportKg", "setTransportKg", "transportTotal", "getTransportTotal", "setTransportTotal", "wastePercent", "getWastePercent", "setWastePercent", "calculateProfitSummary", "", "unitsSold", "getPriceHistory", "Lcom/sante/priceindex/data/model/PriceHistory;", "commodityId", "", "recalculate", "selectCommodity", "commodity", "syncPrices", "toggleFavourite", "app_debug"})
public final class MainViewModel extends androidx.lifecycle.AndroidViewModel {
    @org.jetbrains.annotations.NotNull
    private final com.sante.priceindex.data.repository.CommodityRepository repository = null;
    @org.jetbrains.annotations.NotNull
    private final com.sante.priceindex.utils.UserPreferences prefs = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.lifecycle.LiveData<java.util.List<com.sante.priceindex.data.model.Commodity>> allCommodities = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.lifecycle.LiveData<java.util.List<com.sante.priceindex.data.model.Commodity>> favourites = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.lifecycle.MutableLiveData<com.sante.priceindex.data.model.Commodity> _selectedCommodity = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.lifecycle.LiveData<com.sante.priceindex.data.model.Commodity> selectedCommodity = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.lifecycle.MutableLiveData<com.sante.priceindex.data.model.RrpResult> _rrpResult = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.lifecycle.LiveData<com.sante.priceindex.data.model.RrpResult> rrpResult = null;
    private double transportTotal;
    private double transportKg;
    private double wastePercent;
    private double marginPercent;
    @org.jetbrains.annotations.NotNull
    private final androidx.lifecycle.MutableLiveData<kotlin.Triple<java.lang.Double, java.lang.Double, java.lang.Double>> _profitSummary = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.lifecycle.LiveData<kotlin.Triple<java.lang.Double, java.lang.Double, java.lang.Double>> profitSummary = null;
    
    public MainViewModel(@org.jetbrains.annotations.NotNull
    android.app.Application application) {
        super(null);
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.sante.priceindex.utils.UserPreferences getPrefs() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final androidx.lifecycle.LiveData<java.util.List<com.sante.priceindex.data.model.Commodity>> getAllCommodities() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final androidx.lifecycle.LiveData<java.util.List<com.sante.priceindex.data.model.Commodity>> getFavourites() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final androidx.lifecycle.LiveData<com.sante.priceindex.data.model.Commodity> getSelectedCommodity() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final androidx.lifecycle.LiveData<com.sante.priceindex.data.model.RrpResult> getRrpResult() {
        return null;
    }
    
    public final double getTransportTotal() {
        return 0.0;
    }
    
    public final void setTransportTotal(double p0) {
    }
    
    public final double getTransportKg() {
        return 0.0;
    }
    
    public final void setTransportKg(double p0) {
    }
    
    public final double getWastePercent() {
        return 0.0;
    }
    
    public final void setWastePercent(double p0) {
    }
    
    public final double getMarginPercent() {
        return 0.0;
    }
    
    public final void setMarginPercent(double p0) {
    }
    
    @org.jetbrains.annotations.NotNull
    public final androidx.lifecycle.LiveData<kotlin.Triple<java.lang.Double, java.lang.Double, java.lang.Double>> getProfitSummary() {
        return null;
    }
    
    public final void syncPrices() {
    }
    
    public final void selectCommodity(@org.jetbrains.annotations.NotNull
    com.sante.priceindex.data.model.Commodity commodity) {
    }
    
    public final void recalculate() {
    }
    
    public final void calculateProfitSummary(double unitsSold) {
    }
    
    public final void toggleFavourite(@org.jetbrains.annotations.NotNull
    com.sante.priceindex.data.model.Commodity commodity) {
    }
    
    @org.jetbrains.annotations.NotNull
    public final androidx.lifecycle.LiveData<java.util.List<com.sante.priceindex.data.model.PriceHistory>> getPriceHistory(@org.jetbrains.annotations.NotNull
    java.lang.String commodityId) {
        return null;
    }
}