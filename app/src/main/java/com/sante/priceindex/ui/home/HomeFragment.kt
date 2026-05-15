package com.sante.priceindex.ui.home

import android.content.Intent
import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.sante.priceindex.R
import com.sante.priceindex.databinding.FragmentHomeBinding
import com.sante.priceindex.ui.priceboard.PriceBoardActivity
import com.sante.priceindex.viewmodel.MainViewModel

/**
 * FR-01: Displays today's Mandi prices for all tracked commodities on launch.
 * FR-07: Shows trend indicators per commodity.
 * FR-08: Data sourced from Room cache (synced from Firebase).
 */
class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private val viewModel: MainViewModel by activityViewModels()
    private lateinit var adapter: CommodityAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = CommodityAdapter(
            onItemClick = { commodity ->
                viewModel.selectCommodity(commodity)
                findNavController().navigate(R.id.action_home_to_calculator)
            },
            onFavouriteClick = { commodity ->
                viewModel.toggleFavourite(commodity)
            }
        )

        binding.recyclerCommodities.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerCommodities.adapter = adapter

        viewModel.allCommodities.observe(viewLifecycleOwner) { commodities ->
            adapter.submitList(commodities)
            binding.textLastUpdated.text = if (commodities.isNotEmpty()) {
                "Updated: ${java.text.SimpleDateFormat("dd MMM, hh:mm a", java.util.Locale.getDefault())
                    .format(java.util.Date(commodities.first().lastUpdated))}"
            } else "Fetching prices…"
        }

        // Pull-to-refresh
        binding.swipeRefresh.setOnRefreshListener {
            viewModel.syncPrices()
            binding.swipeRefresh.isRefreshing = false
        }

        // Price Board button (FR-05)
        binding.fabPriceBoard.setOnClickListener {
            startActivity(Intent(requireContext(), PriceBoardActivity::class.java))
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
