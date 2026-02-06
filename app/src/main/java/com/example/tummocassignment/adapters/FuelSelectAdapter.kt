package com.example.tummocassignment.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.tummocassignment.databinding.ItemFuelSelectBinding
import com.example.tummocassignment.model.FuelUiModel

class FuelSelectAdapter(
    private val items: MutableList<FuelUiModel>,
    private val onFuelSelected: (FuelUiModel) -> Unit
) : RecyclerView.Adapter<FuelSelectAdapter.FuelViewHolder>() {

    inner class FuelViewHolder(
        val binding: ItemFuelSelectBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FuelViewHolder {
        val binding = ItemFuelSelectBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return FuelViewHolder(binding)
    }
    override fun onBindViewHolder(holder: FuelViewHolder, position: Int) {
        val item = items[position]
        with(holder.binding) {
            fuelName.text = item.name
            radioBtn.isChecked = item.isSelected
            rootContainer.isSelected = item.isSelected

            root.setOnClickListener {
                selectItem(position)
                onFuelSelected(item)
            }
        }
    }

    override fun getItemCount(): Int = items.size

    private fun selectItem(selectedPosition: Int) {
        items.forEachIndexed { index, fuel ->
            fuel.isSelected = index == selectedPosition
        }
        notifyDataSetChanged()
    }
}
