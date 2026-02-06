package com.example.tummocassignment.ui

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tummocassignment.R
import com.example.tummocassignment.adapters.FilterCategoryAdapter
import com.example.tummocassignment.adapters.FilterValueAdapter
import com.example.tummocassignment.databinding.BottomSheetFilterBinding
import com.example.tummocassignment.domain.VehicleConstants
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class FilterBottomSheet(preSelectedBrands: List<String>,
                        preSelectedFuels: List<String>,
    private val onApplyClick: (List<String>?, List<String>?) -> Unit
) : BottomSheetDialogFragment() {

    private var _binding: BottomSheetFilterBinding? = null
    private val binding get() = _binding!!
    private val selectedBrands = preSelectedBrands.toMutableSet()
    private val selectedFuels = preSelectedFuels.toMutableSet()
    private lateinit var valueAdapter: FilterValueAdapter



    override fun getTheme(): Int {
        return R.style.AppBottomSheetDialogTheme
    }
    private val categoryList = VehicleConstants.FILTER_CATEGORIES
    private val brandList = VehicleConstants.BRANDS
    private val fuelTypeList = VehicleConstants.FUEL_TYPES


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = BottomSheetFilterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.categoryRecycler.layoutManager = LinearLayoutManager(requireContext())
        binding.valueRecycler.layoutManager = LinearLayoutManager(requireContext())

        // Default: Brand selected
        valueAdapter = FilterValueAdapter(brandList, selectedBrands) { }
        binding.valueRecycler.adapter = valueAdapter
        valueAdapter.notifyDataSetChanged()


        val categoryAdapter = FilterCategoryAdapter(categoryList) { position ->
            valueAdapter =
                if (position == 0) {
                FilterValueAdapter(brandList,selectedBrands) { }
            } else {
                FilterValueAdapter(fuelTypeList,selectedFuels){ }
            }
            binding.valueRecycler.adapter = valueAdapter
            valueAdapter.notifyDataSetChanged()

        }

        binding.categoryRecycler.adapter = categoryAdapter

        binding.closeBtn.setOnClickListener { dismiss() }

        binding.applyBtn.setOnClickListener {
            Log.d("FILTER_DEBUG","Apply clicked | Brands=$selectedBrands | Fuels=$selectedFuels")
            onApplyClick.invoke(
                selectedBrands.toList().ifEmpty { null },
                selectedFuels.toList().ifEmpty { null }
            )
            dismiss()
        }

        binding.clearAllBtn.setOnClickListener {

            selectedBrands.clear()
            selectedFuels.clear()
            valueAdapter.clearSelection()
            onApplyClick.invoke(null, null)
            dismiss()        }

    }

    override fun onStart() {
        super.onStart()
        (dialog as? BottomSheetDialog)?.behavior?.apply {
            state = BottomSheetBehavior.STATE_EXPANDED
            skipCollapsed = true
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null   //IMPORTANT to avoid memory leak
    }
}
