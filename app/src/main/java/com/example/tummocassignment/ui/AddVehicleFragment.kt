package com.example.tummocassignment.ui

import android.app.DatePickerDialog
import android.graphics.Typeface
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.tummocassignment.R
import com.example.tummocassignment.data.entity.VehicleEntity
import com.example.tummocassignment.data.local.AppDatabase
import com.example.tummocassignment.data.repository.VehicleRepository
import com.example.tummocassignment.databinding.FragmentAddVehicleBinding
import com.example.tummocassignment.viewmodels.VehicleViewModel
import com.example.tummocassignment.viewmodels.VehicleViewModelFactory
import java.util.Calendar

class AddVehicleFragment : Fragment() {
    private lateinit var binding: FragmentAddVehicleBinding
    private var selectedBrand: String? = null
    private var selectedModel: String? = null
    private var selectedFuel: String? = null
    private var selectedYear: Int? = null

    private lateinit var viewModel: VehicleViewModel


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentAddVehicleBinding.inflate(inflater)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val dao = AppDatabase.getDatabase(requireContext()).vehicleDao()
        val repository = VehicleRepository(dao)
        val factory = VehicleViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[VehicleViewModel::class.java]

        binding.backBtn.setOnClickListener {
            findNavController().popBackStack()
        }
        setupClickListeners()
        binding.addVehicleBtn.setOnClickListener {
            insertVehicle()
        }
    }

    private fun setupClickListeners() {

        binding.brandContainer.setOnClickListener {
            openBrandBottomSheet()
        }
        binding.modelContainer.setOnClickListener {
            // safety check – model disabled until brand selected
            if (selectedBrand == null) return@setOnClickListener
            openModelBottomSheet()
        }
        binding.fuelContainer.setOnClickListener {
            openFuelBottomSheet()
        }
        binding.yearContainer.setOnClickListener {
            showYearPicker()
        }
    }

    private fun showYearPicker() {
        val currentYear = Calendar.getInstance().get(Calendar.YEAR)
        val dialog = DatePickerDialog(
            requireContext(),
            { _, year, _, _ ->
                selectedYear = year
                binding.yearValue.text = year.toString()
                binding.yearValue.setTextColor(
                    ContextCompat.getColor(requireContext(), R.color.black)
                )
                binding.yearValue.setTypeface(
                    binding.yearValue.typeface,
                    Typeface.BOLD
                )
            },
            currentYear,
            0,
            1
        )

        // Hide day & month → YEAR ONLY
        dialog.datePicker.findViewById<View>(
            resources.getIdentifier("day", "id", "android")
        )?.visibility = View.GONE

        dialog.datePicker.findViewById<View>(
            resources.getIdentifier("month", "id", "android")
        )?.visibility = View.GONE

        dialog.show()
    }


    private fun openFuelBottomSheet() {
        FuelBottomSheet(
            selected = selectedFuel
        ) { fuelName ->
            selectedFuel = fuelName
            binding.fuelValue.text = fuelName
            binding.fuelValue.apply {
                setTextColor(ContextCompat.getColor(requireContext(), R.color.black))
                setTypeface(typeface, Typeface.BOLD)
            }
        }.show(parentFragmentManager, "FuelBottomSheet")

    }

    private fun openModelBottomSheet() {
        ModelBottomSheet(
            brand = selectedBrand!!,
            selected = selectedModel
        ) { modelName ->
            selectedModel = modelName
            binding.modelValue.text = modelName
            binding.modelValue.apply {
                setTextColor(ContextCompat.getColor(requireContext(), R.color.black))
                setTypeface(typeface, Typeface.BOLD)
            }
        }.show(parentFragmentManager, "ModelBottomSheet")
    }


    private fun openBrandBottomSheet() {
        BrandBottomSheet(
            selected = selectedBrand
        ) { brandName ->
            // receive brand name from BottomSheet
            selectedBrand = brandName
            // show brand name in UI (NO LOGO)
            binding.brandValue.text = brandName
            binding.brandValue.apply {
                setTextColor(ContextCompat.getColor(requireContext(), R.color.black))
                setTypeface(typeface, Typeface.BOLD)
            }
            // enable Model dropdown after brand selection
            enableModelField()

        }.show(parentFragmentManager, "BrandBottomSheet")
    }

    private fun enableModelField() {
        binding.modelContainer.isEnabled = true
        binding.modelContainer.background =
            ContextCompat.getDrawable(requireContext(), R.drawable.bg_input)

        binding.modelValue.text = "Select a model"
        binding.modelValue.setTextColor(
            ContextCompat.getColor(requireContext(), R.color.grey_600)
        )
    }
    private fun insertVehicle() {
        val vehicle = VehicleEntity(
            brand = selectedBrand!!,
            model = selectedModel!!,
            fuelType = selectedFuel!!,
            vehicleNumber = binding.vehicleNumberInput.text.toString(),
            yearOfPurchase = binding.yearValue.text.toString().toInt(),
            ownerName = binding.ownerNameInput.text.toString()
        )
        viewModel.insertVehicle(vehicle)
        findNavController().popBackStack()
    }

}