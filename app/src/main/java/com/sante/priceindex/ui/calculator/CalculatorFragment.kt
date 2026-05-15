package com.sante.priceindex.ui.calculator

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.*
import android.widget.SeekBar
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.sante.priceindex.databinding.FragmentCalculatorBinding
import com.sante.priceindex.ui.priceboard.PriceBoardActivity
import com.sante.priceindex.viewmodel.MainViewModel

/**
 * FR-02: Enter transport cost per trip/kg.
 * FR-03: Calculates RRP = (MandiPrice + Transport/kg) × (1 + Waste%) × (1 + Margin%).
 * FR-04: Adjust Waste% and Margin% independently via sliders.
 */
class CalculatorFragment : Fragment() {

    private var _binding: FragmentCalculatorBinding? = null
    private val binding get() = _binding!!
    private val viewModel: MainViewModel by activityViewModels()
    private var suppressUpdate = false

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentCalculatorBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Observe selected commodity
        viewModel.selectedCommodity.observe(viewLifecycleOwner) { commodity ->
            commodity ?: return@observe
            binding.textSelectedCommodity.text = commodity.name
            binding.textMandiBasePrice.text = "Mandi Price: ₹${commodity.mandiPricePerKg}/kg"
        }

        // Observe RRP result
        viewModel.rrpResult.observe(viewLifecycleOwner) { result ->
            result ?: return@observe
            binding.textRrp.text = "₹${result.rrpPerKg}/kg"
            binding.textNetProfit.text = "Net Profit: ₹${result.netProfitPerKg}/kg"
            binding.textTransportPerKg.text = "Transport/kg: ₹${String.format("%.2f", result.transportCostPerKg)}"
        }

        // Restore saved values
        suppressUpdate = true
        binding.editTransportTotal.setText(viewModel.transportTotal.toString())
        binding.editTransportKg.setText(viewModel.transportKg.toString())
        binding.seekbarWaste.progress = viewModel.wastePercent.toInt()
        binding.seekbarMargin.progress = viewModel.marginPercent.toInt()
        binding.textWasteValue.text = "${viewModel.wastePercent.toInt()}%"
        binding.textMarginValue.text = "${viewModel.marginPercent.toInt()}%"
        suppressUpdate = false

        // Transport inputs
        val transportWatcher = object : TextWatcher {
            override fun afterTextChanged(s: Editable?) { onInputChanged() }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        }
        binding.editTransportTotal.addTextChangedListener(transportWatcher)
        binding.editTransportKg.addTextChangedListener(transportWatcher)

        // Waste % slider
        binding.seekbarWaste.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar?, progress: Int, fromUser: Boolean) {
                binding.textWasteValue.text = "$progress%"
                viewModel.wastePercent = progress.toDouble()
                if (!suppressUpdate) viewModel.recalculate()
            }
            override fun onStartTrackingTouch(sb: SeekBar?) {}
            override fun onStopTrackingTouch(sb: SeekBar?) {}
        })

        // Margin % slider
        binding.seekbarMargin.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar?, progress: Int, fromUser: Boolean) {
                binding.textMarginValue.text = "$progress%"
                viewModel.marginPercent = progress.toDouble()
                if (!suppressUpdate) viewModel.recalculate()
            }
            override fun onStartTrackingTouch(sb: SeekBar?) {}
            override fun onStopTrackingTouch(sb: SeekBar?) {}
        })

        // Show Price Board button
        binding.btnShowBoard.setOnClickListener {
            startActivity(Intent(requireContext(), PriceBoardActivity::class.java))
        }
    }

    private fun onInputChanged() {
        if (suppressUpdate) return
        viewModel.transportTotal = binding.editTransportTotal.text.toString().toDoubleOrNull() ?: 0.0
        viewModel.transportKg = binding.editTransportKg.text.toString().toDoubleOrNull() ?: 1.0
        viewModel.recalculate()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
