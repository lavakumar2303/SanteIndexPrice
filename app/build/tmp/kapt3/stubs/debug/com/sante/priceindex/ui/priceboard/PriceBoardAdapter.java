package com.sante.priceindex.ui.priceboard;

/**
 * Adapter for the full-screen price board.
 * FR-06: Supports runtime font-size adjustment.
 * NFR-03: Minimum 16sp; default 48sp for stall display.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00122\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u0012\u0013B\u000f\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005J\u001c\u0010\n\u001a\u00020\b2\n\u0010\u000b\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\f\u001a\u00020\rH\u0016J\u001c\u0010\u000e\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\rH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2 = {"Lcom/sante/priceindex/ui/priceboard/PriceBoardAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/sante/priceindex/data/model/Commodity;", "Lcom/sante/priceindex/ui/priceboard/PriceBoardAdapter$ViewHolder;", "fontSize", "", "(F)V", "adjustFontSize", "", "delta", "onBindViewHolder", "holder", "position", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "DiffCallback", "ViewHolder", "app_debug"})
public final class PriceBoardAdapter extends androidx.recyclerview.widget.ListAdapter<com.sante.priceindex.data.model.Commodity, com.sante.priceindex.ui.priceboard.PriceBoardAdapter.ViewHolder> {
    private float fontSize;
    @org.jetbrains.annotations.NotNull
    public static final com.sante.priceindex.ui.priceboard.PriceBoardAdapter.DiffCallback DiffCallback = null;
    
    public PriceBoardAdapter(float fontSize) {
        super(null);
    }
    
    public final void adjustFontSize(float delta) {
    }
    
    @java.lang.Override
    @org.jetbrains.annotations.NotNull
    public com.sante.priceindex.ui.priceboard.PriceBoardAdapter.ViewHolder onCreateViewHolder(@org.jetbrains.annotations.NotNull
    android.view.ViewGroup parent, int viewType) {
        return null;
    }
    
    @java.lang.Override
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull
    com.sante.priceindex.ui.priceboard.PriceBoardAdapter.ViewHolder holder, int position) {
    }
    
    public PriceBoardAdapter() {
        super(null);
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016\u00a8\u0006\t"}, d2 = {"Lcom/sante/priceindex/ui/priceboard/PriceBoardAdapter$DiffCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/sante/priceindex/data/model/Commodity;", "()V", "areContentsTheSame", "", "a", "b", "areItemsTheSame", "app_debug"})
    public static final class DiffCallback extends androidx.recyclerview.widget.DiffUtil.ItemCallback<com.sante.priceindex.data.model.Commodity> {
        
        private DiffCallback() {
            super();
        }
        
        @java.lang.Override
        public boolean areItemsTheSame(@org.jetbrains.annotations.NotNull
        com.sante.priceindex.data.model.Commodity a, @org.jetbrains.annotations.NotNull
        com.sante.priceindex.data.model.Commodity b) {
            return false;
        }
        
        @java.lang.Override
        public boolean areContentsTheSame(@org.jetbrains.annotations.NotNull
        com.sante.priceindex.data.model.Commodity a, @org.jetbrains.annotations.NotNull
        com.sante.priceindex.data.model.Commodity b) {
            return false;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2 = {"Lcom/sante/priceindex/ui/priceboard/PriceBoardAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/sante/priceindex/databinding/ItemPriceBoardBinding;", "(Lcom/sante/priceindex/ui/priceboard/PriceBoardAdapter;Lcom/sante/priceindex/databinding/ItemPriceBoardBinding;)V", "bind", "", "commodity", "Lcom/sante/priceindex/data/model/Commodity;", "fontSize", "", "app_debug"})
    public final class ViewHolder extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        @org.jetbrains.annotations.NotNull
        private final com.sante.priceindex.databinding.ItemPriceBoardBinding binding = null;
        
        public ViewHolder(@org.jetbrains.annotations.NotNull
        com.sante.priceindex.databinding.ItemPriceBoardBinding binding) {
            super(null);
        }
        
        public final void bind(@org.jetbrains.annotations.NotNull
        com.sante.priceindex.data.model.Commodity commodity, float fontSize) {
        }
    }
}