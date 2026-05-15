package com.sante.priceindex.ui.priceboard

import android.os.Bundle
import android.view.*
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.sante.priceindex.databinding.ActivityPriceBoardBinding
import com.sante.priceindex.viewmodel.MainViewModel

/**
 * FR-05: Full-screen Price Board showing commodity names + RRPs.
 * FR-06: Font size adjustable for 3+ metre readability.
 * NFR-04: Yellow (#FFD600) on Black (#000000) — 21:1 contrast ratio (exceeds WCAG AAA 7:1).
 */
class PriceBoardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPriceBoardBinding
    private val viewModel: MainViewModel by viewModels()
    private lateinit var adapter: PriceBoardAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Full-screen immersive
        window.decorView.systemUiVisibility = (
            View.SYSTEM_UI_FLAG_FULLSCREEN or
            View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
        )

        binding = ActivityPriceBoardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val fontSize = viewModel.prefs.priceBoardFontSize
        adapter = PriceBoardAdapter(fontSize.toFloat())

        binding.recyclerPriceBoard.layoutManager = LinearLayoutManager(this)
        binding.recyclerPriceBoard.adapter = adapter

        viewModel.allCommodities.observe(this) { commodities ->
            // Show favourites first, then all
            val sorted = commodities.sortedByDescending { it.isFavourite }
            adapter.submitList(sorted)
        }

        // Font size controls
        binding.btnFontIncrease.setOnClickListener {
            adapter.adjustFontSize(4f)
            viewModel.prefs.priceBoardFontSize += 4
        }
        binding.btnFontDecrease.setOnClickListener {
            adapter.adjustFontSize(-4f)
            viewModel.prefs.priceBoardFontSize -= 4
        }

        binding.btnClose.setOnClickListener { finish() }
    }
}
