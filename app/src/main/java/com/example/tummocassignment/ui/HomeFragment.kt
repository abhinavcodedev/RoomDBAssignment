package com.example.tummocassignment.ui

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tummocassignment.R
import com.example.tummocassignment.adapters.VehicleListAdapter
import com.example.tummocassignment.data.entity.VehicleEntity
import com.example.tummocassignment.data.local.AppDatabase
import com.example.tummocassignment.data.repository.VehicleRepository
import com.example.tummocassignment.databinding.FragmentHomeBinding
import com.example.tummocassignment.utils.toUiModel
import com.example.tummocassignment.viewmodels.VehicleViewModel
import com.example.tummocassignment.viewmodels.VehicleViewModelFactory


class HomeFragment : Fragment() {

    private lateinit var binding: FragmentHomeBinding
    private lateinit var viewModel: VehicleViewModel
    private lateinit var Vehicleadapter: VehicleListAdapter


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentHomeBinding.inflate(inflater)
        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val dao = AppDatabase.getDatabase(requireContext()).vehicleDao()
        val repository = VehicleRepository(dao)
        val factory = VehicleViewModelFactory(repository)

        viewModel = ViewModelProvider(this, factory)[VehicleViewModel::class.java]

        binding.filterButton.setOnClickListener {
            val selectedBrands = viewModel.getSelectedBrands()
            val selectedFuels = viewModel.getSelectedFuels()
            FilterBottomSheet(preSelectedBrands = selectedBrands,
                preSelectedFuels = selectedFuels) { brands, fuels ->
                Log.d("FILTER_DEBUG","HomeFragment received | Brands=$brands | Fuels=$fuels")
                viewModel.applyFilter(brands, fuels)
            }.show(
                parentFragmentManager,
                "FilterBottomSheet"
            )
        }
        setupRecycler()

        lifecycleScope.launchWhenStarted {
            viewModel.filteredVehicles.collect { list ->
                Log.d("FILTER_DEBUG", "UI received list size=${list.size}")
                if (list.isEmpty()) {
                    showEmptyState()
                } else {
                    showVehicleList(list)
                }
            }
        }

        lifecycleScope.launchWhenStarted {
            viewModel.totalVehicleCount.collect { count ->
                binding.totalVehicleText.text = count.toString()
            }
        }

        lifecycleScope.launchWhenStarted {
            viewModel.totalElectricCount.collect { count ->
                binding.totalEvText.text = count.toString()
            }
        }

        binding.addVehicleButton.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_addVehicleFragment)
        }
    }

    private fun showVehicleList(entityList: List<VehicleEntity>) {
        binding.emptyStateContainer.visibility = View.GONE
        binding.tableHeader.visibility = View.VISIBLE
        binding.tableDivider.visibility = View.VISIBLE
        binding.vehicleRecycler.visibility = View.VISIBLE
        val uiList = entityList.map { it.toUiModel() }
        Vehicleadapter.updateList(uiList)
    }

    private fun showEmptyState() {
        binding.emptyStateContainer.visibility = View.VISIBLE
        binding.tableHeader.visibility = View.GONE
        binding.tableDivider.visibility = View.GONE
        binding.vehicleRecycler.visibility = View.GONE
    }

    private fun setupRecycler() {
        Vehicleadapter = VehicleListAdapter(emptyList())

        binding.vehicleRecycler.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = Vehicleadapter
        }
    }

}