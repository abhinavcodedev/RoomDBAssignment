package com.example.tummocassignment.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tummocassignment.R
import com.example.tummocassignment.adapters.FuelSelectAdapter
import com.example.tummocassignment.databinding.BottomSheetSelectFuelBinding
import com.example.tummocassignment.model.FuelUiModel
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class FuelBottomSheet(
    private val selected: String?,
    private val onFuelSelected: (String) -> Unit
) : BottomSheetDialogFragment() {

    private var _binding: BottomSheetSelectFuelBinding? = null
    private val binding get() = _binding!!

    override fun getTheme(): Int = R.style.AppBottomSheetDialogTheme

    private val fuelList = mutableListOf(
        FuelUiModel("Petrol"),
        FuelUiModel("Electric"),
        FuelUiModel("Diesel"),
        FuelUiModel("CNG")
    )

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = BottomSheetSelectFuelBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        fuelList.forEach {
            it.isSelected = it.name == selected
        }

        val adapter = FuelSelectAdapter(fuelList) { fuel ->
            onFuelSelected(fuel.name)
            dismiss()
        }

        binding.fuelRecycler.layoutManager = LinearLayoutManager(requireContext())
        binding.fuelRecycler.adapter = adapter

        binding.closeBtn.setOnClickListener { dismiss() }
    }
}
