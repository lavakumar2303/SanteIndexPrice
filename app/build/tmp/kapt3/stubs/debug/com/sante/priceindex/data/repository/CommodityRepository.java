package com.sante.priceindex.data.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000eJ\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000eJ\u001a\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u000f0\u000e2\u0006\u0010\u0014\u001a\u00020\u0015J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\u0016\u0010\u0018\u001a\u00020\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002J\u0006\u0010\u001a\u001a\u00020\u0017J\u0019\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0010H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u001dR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u001e"}, d2 = {"Lcom/sante/priceindex/data/repository/CommodityRepository;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "dao", "Lcom/sante/priceindex/data/firebase/CommodityDao;", "db", "Lcom/sante/priceindex/data/firebase/AppDatabase;", "firebaseRef", "Lcom/google/firebase/database/DatabaseReference;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "getAllCommodities", "Landroidx/lifecycle/LiveData;", "", "Lcom/sante/priceindex/data/model/Commodity;", "getFavourites", "getPriceHistory", "Lcom/sante/priceindex/data/model/PriceHistory;", "commodityId", "", "loadLocalFallback", "", "saveToDb", "commodities", "syncFromFirebase", "toggleFavourite", "commodity", "(Lcom/sante/priceindex/data/model/Commodity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class CommodityRepository {
    @org.jetbrains.annotations.NotNull
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull
    private final com.sante.priceindex.data.firebase.AppDatabase db = null;
    @org.jetbrains.annotations.NotNull
    private final com.sante.priceindex.data.firebase.CommodityDao dao = null;
    @org.jetbrains.annotations.NotNull
    private final com.google.firebase.database.DatabaseReference firebaseRef = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.CoroutineScope scope = null;
    
    public CommodityRepository(@org.jetbrains.annotations.NotNull
    android.content.Context context) {
        super();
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
    public final androidx.lifecycle.LiveData<java.util.List<com.sante.priceindex.data.model.PriceHistory>> getPriceHistory(@org.jetbrains.annotations.NotNull
    java.lang.String commodityId) {
        return null;
    }
    
    public final void syncFromFirebase() {
    }
    
    private final void loadLocalFallback() {
    }
    
    private final void saveToDb(java.util.List<com.sante.priceindex.data.model.Commodity> commodities) {
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object toggleFavourite(@org.jetbrains.annotations.NotNull
    com.sante.priceindex.data.model.Commodity commodity, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}