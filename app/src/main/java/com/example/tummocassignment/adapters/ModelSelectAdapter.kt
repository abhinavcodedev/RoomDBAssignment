package com.example.tummocassignment.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.tummocassignment.databinding.ItemModelSelectBinding
import com.example.tummocassignment.model.ModelUiModel

class ModelSelectAdapter(
    private val items: MutableList<ModelUiModel>,
    private val onModelSelected: (ModelUiModel) -> Unit
) : RecyclerView.Adapter<ModelSelectAdapter.ModelViewHolder>() {

    inner class ModelViewHolder(
        val binding: ItemModelSelectBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ModelViewHolder {
        val binding = ItemModelSelectBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ModelViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ModelViewHolder, position: Int) {
        val item = items[position]
        with(holder.binding) {
            modelName.text = item.name
            radioBtn.isChecked = item.isSelected
            rootContainer.isSelected = item.isSelected
            root.setOnClickListener {
                selectItem(position)
                onModelSelected(item)
            }
        }
    }

    override fun getItemCount(): Int = items.size

    private fun selectItem(selectedPosition: Int) {
        items.forEachIndexed { index, model ->
            model.isSelected = index == selectedPosition
        }
        notifyDataSetChanged()
    }
}
