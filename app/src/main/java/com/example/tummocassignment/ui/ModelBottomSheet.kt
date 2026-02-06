package com.example.tummocassignment.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tummocassignment.R
import com.example.tummocassignment.adapters.ModelSelectAdapter
import com.example.tummocassignment.databinding.BottomSheetSelectModelBinding
import com.example.tummocassignment.model.ModelUiModel
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import kotlin.collections.forEach

class ModelBottomSheet(
    private val brand: String,
    private val selected: String?,
    private val onModelSelected: (String) -> Unit
) : BottomSheetDialogFragment() {

    private var _binding: BottomSheetSelectModelBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: ModelSelectAdapter

    override fun getTheme(): Int = R.style.AppBottomSheetDialogTheme

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = BottomSheetSelectModelBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val modelList = getModelsForBrand(brand)

        // preselect model if exists
        modelList.forEach {
            it.isSelected = it.name == selected
        }

        adapter = ModelSelectAdapter(modelList) { model ->
            onModelSelected(model.name)
            dismiss()
        }

        binding.modelRecycler.layoutManager = LinearLayoutManager(requireContext())
        binding.modelRecycler.adapter = adapter

        binding.closeBtn.setOnClickListener {
            dismiss()
        }
    }

    private fun getModelsForBrand(brand: String): MutableList<ModelUiModel> {
        return when (brand) {

            "Honda" -> mutableListOf(
                ModelUiModel("Activa 4G"),
                ModelUiModel("Activa 5G"),
                ModelUiModel("Activa 6G"),
                ModelUiModel("Activa 125"),
                ModelUiModel("Activa 125 BS6"),
                ModelUiModel("Activa H-Smart"),
                ModelUiModel("Shine"),
                ModelUiModel("Unicorn"),
                ModelUiModel("Hornet"),
                ModelUiModel("SP 125")
            )

            "Tata" -> mutableListOf(
                ModelUiModel("Nexon"),
                ModelUiModel("Punch"),
                ModelUiModel("Harrier"),
                ModelUiModel("Safari"),
                ModelUiModel("Altroz"),
                ModelUiModel("Tiago"),
                ModelUiModel("Tigor"),
                ModelUiModel("Nexon EV"),
                ModelUiModel("Punch EV"),
                ModelUiModel("Safari Facelift")
            )

            "Hero" -> mutableListOf(
                ModelUiModel("Splendor Plus"),
                ModelUiModel("HF Deluxe"),
                ModelUiModel("Glamour"),
                ModelUiModel("Xpulse 200"),
                ModelUiModel("Xtreme 160R"),
                ModelUiModel("Passion Pro"),
                ModelUiModel("Maestro Edge"),
                ModelUiModel("Destini 125"),
                ModelUiModel("Super Splendor"),
                ModelUiModel("Karizma ZMR")
            )
            "Bajaj" -> mutableListOf(
                ModelUiModel("Pulsar 150"),
                ModelUiModel("Pulsar NS200"),
                ModelUiModel("Dominar 400"),
                ModelUiModel("Avenger Street 160"),
                ModelUiModel("Avenger Street 220"),
                ModelUiModel("Platina 100"),
                ModelUiModel("CT 100"),
                ModelUiModel("Chetak"),
                ModelUiModel("Pulsar 125"),
                ModelUiModel("Bajaj RE")
            )
            "Yamaha" -> mutableListOf(
                ModelUiModel("FZ-FI V3"),
                ModelUiModel("FZ25"),
                ModelUiModel("MT-15"),
                ModelUiModel("MT-03"),
                ModelUiModel("R15 V4"),
                ModelUiModel("R3"),
                ModelUiModel("Aerox 155"),
                ModelUiModel("Ray ZR 125"),
                ModelUiModel("Fascino 125"),
                ModelUiModel("XSR 155"),
            )
            else -> mutableListOf(
                ModelUiModel("Model 1"),
                ModelUiModel("Model 2"),
                ModelUiModel("Model 3")
            )
        }
    }

}