package com.example.tummocassignment.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.tummocassignment.databinding.ItemFilterCategoryBinding

class FilterCategoryAdapter(
    private val items: List<String>,
    private val onItemClick: (Int) -> Unit
) : RecyclerView.Adapter<FilterCategoryAdapter.ViewHolder>() {

    private var selectedPosition = 0
    inner class ViewHolder(
        val binding: ItemFilterCategoryBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemFilterCategoryBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.binding.categoryText.text = items[position]
        holder.binding.root.isSelected = position == selectedPosition
        holder.binding.root.setOnClickListener {
            selectedPosition = position
            notifyDataSetChanged()
            onItemClick(position)
        }

    }


    override fun getItemCount(): Int = items.size
}
