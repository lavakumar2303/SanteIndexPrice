package com.sante.priceindex.data.model;

/**
 * Holds the result of the cost-plus RRP calculation.
 * Formula: RRP = (MandiPrice + Transport/kg) × (1 + Waste%) × (1 + Margin%)
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0005H\u00c6\u0003JO\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010 \u001a\u00020!H\u00d6\u0001J\t\u0010\"\u001a\u00020#H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\t\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000f\u00a8\u0006$"}, d2 = {"Lcom/sante/priceindex/data/model/RrpResult;", "", "commodity", "Lcom/sante/priceindex/data/model/Commodity;", "transportCostPerKg", "", "wastePercent", "marginPercent", "rrpPerKg", "grossRevenuePerKg", "netProfitPerKg", "(Lcom/sante/priceindex/data/model/Commodity;DDDDDD)V", "getCommodity", "()Lcom/sante/priceindex/data/model/Commodity;", "getGrossRevenuePerKg", "()D", "getMarginPercent", "getNetProfitPerKg", "getRrpPerKg", "getTransportCostPerKg", "getWastePercent", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_debug"})
public final class RrpResult {
    @org.jetbrains.annotations.NotNull
    private final com.sante.priceindex.data.model.Commodity commodity = null;
    private final double transportCostPerKg = 0.0;
    private final double wastePercent = 0.0;
    private final double marginPercent = 0.0;
    private final double rrpPerKg = 0.0;
    private final double grossRevenuePerKg = 0.0;
    private final double netProfitPerKg = 0.0;
    
    public RrpResult(@org.jetbrains.annotations.NotNull
    com.sante.priceindex.data.model.Commodity commodity, double transportCostPerKg, double wastePercent, double marginPercent, double rrpPerKg, double grossRevenuePerKg, double netProfitPerKg) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.sante.priceindex.data.model.Commodity getCommodity() {
        return null;
    }
    
    public final double getTransportCostPerKg() {
        return 0.0;
    }
    
    public final double getWastePercent() {
        return 0.0;
    }
    
    public final double getMarginPercent() {
        return 0.0;
    }
    
    public final double getRrpPerKg() {
        return 0.0;
    }
    
    public final double getGrossRevenuePerKg() {
        return 0.0;
    }
    
    public final double getNetProfitPerKg() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.sante.priceindex.data.model.Commodity component1() {
        return null;
    }
    
    public final double component2() {
        return 0.0;
    }
    
    public final double component3() {
        return 0.0;
    }
    
    public final double component4() {
        return 0.0;
    }
    
    public final double component5() {
        return 0.0;
    }
    
    public final double component6() {
        return 0.0;
    }
    
    public final double component7() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.sante.priceindex.data.model.RrpResult copy(@org.jetbrains.annotations.NotNull
    com.sante.priceindex.data.model.Commodity commodity, double transportCostPerKg, double wastePercent, double marginPercent, double rrpPerKg, double grossRevenuePerKg, double netProfitPerKg) {
        return null;
    }
    
    @java.lang.Override
    public boolean equals(@org.jetbrains.annotations.Nullable
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override
    @org.jetbrains.annotations.NotNull
    public java.lang.String toString() {
        return null;
    }
}