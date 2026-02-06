package com.example.tummocassignment.adapters

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.tummocassignment.databinding.ItemFilterValueBinding

class FilterValueAdapter(
    private val items: List<String>,
    private val selectedItems: MutableSet<String>,
    private val onSelectionChanged: (Set<String>) -> Unit
) : RecyclerView.Adapter<FilterValueAdapter.ViewHolder>() {

//    private val selectedItems = mutableSetOf<String>()

    inner class ViewHolder(
        val binding: ItemFilterValueBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemFilterValueBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]

        holder.binding.valueText.text = item
        holder.binding.checkBox.isChecked = selectedItems.contains(item)

        holder.binding.root.setOnClickListener {
            if (selectedItems.contains(item)) {
                selectedItems.remove(item)
            } else {
                selectedItems.add(item)
            }
            Log.d("FILTER_DEBUG", "Value clicked: $item | Current selection=$selectedItems")
            onSelectionChanged(selectedItems)
            notifyItemChanged(position)
        }
    }

    override fun getItemCount(): Int = items.size

    fun clearSelection() {
        selectedItems.clear()
        onSelectionChanged(emptySet())
        notifyDataSetChanged()
    }

}
