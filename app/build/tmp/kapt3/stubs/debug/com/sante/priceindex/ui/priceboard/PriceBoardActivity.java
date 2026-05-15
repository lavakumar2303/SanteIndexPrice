package com.sante.priceindex.ui.priceboard;

/**
 * FR-05: Full-screen Price Board showing commodity names + RRPs.
 * FR-06: Font size adjustable for 3+ metre readability.
 * NFR-04: Yellow (#FFD600) on Black (#000000) — 21:1 contrast ratio (exceeds WCAG AAA 7:1).
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0011"}, d2 = {"Lcom/sante/priceindex/ui/priceboard/PriceBoardActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "adapter", "Lcom/sante/priceindex/ui/priceboard/PriceBoardAdapter;", "binding", "Lcom/sante/priceindex/databinding/ActivityPriceBoardBinding;", "viewModel", "Lcom/sante/priceindex/viewmodel/MainViewModel;", "getViewModel", "()Lcom/sante/priceindex/viewmodel/MainViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "app_debug"})
public final class PriceBoardActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.sante.priceindex.databinding.ActivityPriceBoardBinding binding;
    @org.jetbrains.annotations.NotNull
    private final kotlin.Lazy viewModel$delegate = null;
    private com.sante.priceindex.ui.priceboard.PriceBoardAdapter adapter;
    
    public PriceBoardActivity() {
        super();
    }
    
    private final com.sante.priceindex.viewmodel.MainViewModel getViewModel() {
        return null;
    }
    
    @java.lang.Override
    protected void onCreate(@org.jetbrains.annotations.Nullable
    android.os.Bundle savedInstanceState) {
    }
}