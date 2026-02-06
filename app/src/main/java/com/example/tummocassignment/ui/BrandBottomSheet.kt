package com.example.tummocassignment.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tummocassignment.R
import com.example.tummocassignment.adapters.BrandSelectAdapter
import com.example.tummocassignment.databinding.BottomSheetSelectBrandBinding
import com.example.tummocassignment.model.BrandUiModel
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class BrandBottomSheet( private val selected: String?,
                        private val onBrandSelected: (String) -> Unit): BottomSheetDialogFragment() {

    private var _binding: BottomSheetSelectBrandBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: BrandSelectAdapter

    private val brandList = mutableListOf(
        BrandUiModel("Tata", R.drawable.tata),
        BrandUiModel("Honda", R.drawable.honda),
        BrandUiModel("Hero", R.drawable.hero),
        BrandUiModel("Bajaj", R.drawable.bajaj),
        BrandUiModel("Yamaha", R.drawable.yamaha),
        BrandUiModel("Other")
    )
    override fun getTheme(): Int = R.style.AppBottomSheetDialogTheme

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = BottomSheetSelectBrandBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = BrandSelectAdapter(brandList) { selectedBrand ->
            onBrandSelected(selectedBrand.name)
            dismiss()
        }
        binding.brandRecycler.layoutManager = LinearLayoutManager(requireContext())
        binding.brandRecycler.adapter = adapter

        brandList.forEach {
            it.isSelected = it.name == selected
        }
        binding.closeBtn.setOnClickListener {
            dismiss()
        }
    }
}