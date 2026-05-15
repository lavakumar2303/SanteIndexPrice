package com.sante.priceindex.ui.trends

import android.graphics.Color
import android.os.Bundle
import android.view.*
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.github.mikephil.charting.data.*
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter
import com.sante.priceindex.databinding.FragmentTrendsBinding
import com.sante.priceindex.viewmodel.MainViewModel
import java.text.SimpleDateFormat
import java.util.*

/**
 * FR-11: 7-day historical price chart per commodity (Good-to-Have).
 * FR-07: Trend indicators also visible here.
 */
class TrendsFragment : Fragment() {

    private var _binding: FragmentTrendsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: MainViewModel by activityViewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentTrendsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val chart = binding.lineChart
        chart.description.isEnabled = false
        chart.setBackgroundColor(Color.WHITE)
        chart.xAxis.granularity = 1f

        viewModel.allCommodities.observe(viewLifecycleOwner) { commodities ->
            if (commodities.isEmpty()) return@observe

            val names = commodities.map { it.name }
            val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, names)
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            binding.spinnerCommodity.adapter = adapter

            binding.spinnerCommodity.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(parent: AdapterView<*>?, v: View?, pos: Int, id: Long) {
                    val commodity = commodities[pos]
                    viewModel.getPriceHistory(commodity.id).observe(viewLifecycleOwner) { history ->
                        if (history.isEmpty()) {
                            chart.clear()
                            return@observe
                        }
                        val sorted = history.sortedBy { it.date }
                        val entries = sorted.mapIndexed { i, h -> Entry(i.toFloat(), h.price.toFloat()) }
                        val sdf = SimpleDateFormat("dd/MM", Locale.getDefault())
                        val labels = sorted.map { sdf.format(Date(it.date)) }

                        val dataSet = LineDataSet(entries, "${commodity.name} Price (₹/kg)").apply {
                            color = Color.parseColor("#1B5E20")
                            setCircleColor(Color.parseColor("#1B5E20"))
                            lineWidth = 2f
                            circleRadius = 4f
                            valueTextSize = 12f
                        }
                        chart.xAxis.valueFormatter = IndexAxisValueFormatter(labels)
                        chart.data = LineData(dataSet)
                        chart.invalidate()
                    }
                }
                override fun onNothingSelected(parent: AdapterView<*>?) {}
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
