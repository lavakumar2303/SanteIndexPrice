package com.sante.priceindex.ui.profit

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.sante.priceindex.databinding.FragmentProfitBinding
import com.sante.priceindex.viewmodel.MainViewModel

/**
 * FR-09: Shows Gross Revenue, Total Cost, and Net Profit for a market day.
 * Financial literacy module — helps vendors distinguish gross sales from net profit.
 */
class ProfitFragment : Fragment() {

    private var _binding: FragmentProfitBinding? = null
    private val binding get() = _binding!!
    private val viewModel: MainViewModel by activityViewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentProfitBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.rrpResult.observe(viewLifecycleOwner) { result ->
            if (result != null) {
                binding.textCommodityName.text = result.commodity.name
                binding.textRrpSummary.text = "RRP: ₹${result.rrpPerKg}/kg"
            } else {
                binding.textCommodityName.text = "No commodity selected"
            }
        }

        binding.btnCalculateProfit.setOnClickListener {
            val units = binding.editUnitsSold.text.toString().toDoubleOrNull()
            if (units == null || units <= 0) {
                binding.editUnitsSold.error = "Enter valid kg sold"
                return@setOnClickListener
            }
            viewModel.calculateProfitSummary(units)
        }

        viewModel.profitSummary.observe(viewLifecycleOwner) { summary ->
            summary ?: return@observe
            val (gross, cost, net) = summary
            binding.textGrossRevenue.text = "Gross Revenue: ₹$gross"
            binding.textTotalCost.text    = "Total Cost:    ₹$cost"
            binding.textNetProfit.text    = "Net Profit:    ₹$net"
            binding.textProfitExplainer.text = when {
                net > 0  -> "✅ You made a profit of ₹$net today!"
                net == 0.0 -> "⚠️ Break-even — no profit, no loss."
                else     -> "❌ Loss of ₹${-net}. Consider adjusting your margin."
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
