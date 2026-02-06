package com.example.tummocassignment.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.tummocassignment.databinding.ItemBrandSelectBinding
import com.example.tummocassignment.model.BrandUiModel

class BrandSelectAdapter(
    private val items: List<BrandUiModel>,
    private val onBrandSelected: (BrandUiModel) -> Unit
) : RecyclerView.Adapter<BrandSelectAdapter.BrandViewHolder>() {

    inner class BrandViewHolder(
         val binding: ItemBrandSelectBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BrandViewHolder {
        val binding = ItemBrandSelectBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return BrandViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BrandViewHolder, position: Int) {
        val item = items[position]

        with(holder.binding) {
            brandName.text = item.name

            if (item.logoRes != null) {
                brandIcon.visibility = View.VISIBLE
                brandIcon.setImageResource(item.logoRes)
            } else {
                brandIcon.visibility = View.GONE
            }

            radioBtn.isChecked = item.isSelected
            rootContainer.isSelected = item.isSelected

            root.setOnClickListener {
                selectItem(position)          // ✅ use position directly
                onBrandSelected(item)
            }
        }
    }


    override fun getItemCount(): Int = items.size

    private fun selectItem(selectedPosition: Int) {
        val previous = items.indexOfFirst { it.isSelected }

        if (previous == selectedPosition) return

        if (previous != -1) {
            items[previous].isSelected = false
            notifyItemChanged(previous)
        }
        items[selectedPosition].isSelected = true
        notifyItemChanged(selectedPosition)
    }

}
