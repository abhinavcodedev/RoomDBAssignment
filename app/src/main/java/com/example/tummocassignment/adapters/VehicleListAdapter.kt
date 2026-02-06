package com.example.tummocassignment.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.tummocassignment.data.entity.VehicleEntity
import com.example.tummocassignment.databinding.ItemVehicleRowBinding
import com.example.tummocassignment.model.VehicleUiModel

class VehicleListAdapter(
    private var items: List<VehicleUiModel>
) : RecyclerView.Adapter<VehicleListAdapter.VehicleViewHolder>() {

    inner class VehicleViewHolder(
        private val binding: ItemVehicleRowBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: VehicleUiModel) {
            binding.modelText.text = item.model
            binding.brandText.text = item.brand
            binding.vehicleNumberText.text = item.vehicleNumber
            binding.fuelText.text = item.fuelType
            binding.yearText.text = item.year.toString()
            binding.ageText.text = item.age
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VehicleViewHolder {
        val binding = ItemVehicleRowBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return VehicleViewHolder(binding)
    }

    override fun onBindViewHolder(holder: VehicleViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size
    fun updateList(newList: List<VehicleUiModel>) {
        items = newList
        notifyDataSetChanged()
    }
}
