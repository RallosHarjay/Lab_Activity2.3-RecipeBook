package com.example.recipebook.models

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.recipebook.R

class RecipeAdapter(
    private var items: List<ListItem> = listOf(),
    private val onRecipeClick: (Recipe) -> Unit
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        private const val TYPE_HEADER = 0
        private const val TYPE_RECIPE = 1
    }

    override fun getItemViewType(position: Int): Int {
        return when (val item = items[position]) {
            is ListItem.HeaderItem -> TYPE_HEADER
            is ListItem.RecipeItem -> TYPE_RECIPE
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return when (viewType) {
            TYPE_HEADER -> {
                val view = LayoutInflater.from(parent.context)
                    .inflate(R.layout.item_header, parent, false)
                HeaderViewHolder(view)
            }
            TYPE_RECIPE -> {
                val view = LayoutInflater.from(parent.context)
                    .inflate(R.layout.item_recipe, parent, false)
                RecipeViewHolder(view, onRecipeClick)
            }
            else -> throw IllegalArgumentException("Invalid view type")
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (val item = items[position]) {
            is ListItem.HeaderItem -> (holder as HeaderViewHolder).bind(item.title)
            is ListItem.RecipeItem -> (holder as RecipeViewHolder).bind(item.recipe)
        }
    }

    override fun getItemCount(): Int = items.size

    fun getItem(position: Int): ListItem = items[position]

    fun setItems(newItems: List<ListItem>) {
        items = newItems
        notifyDataSetChanged()
    }

    class HeaderViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvHeader: TextView = itemView.findViewById(R.id.tvHeader)
        fun bind(title: String) {
            tvHeader.text = title
        }
    }

    class RecipeViewHolder(
        itemView: View,
        private val onClick: (Recipe) -> Unit
    ) : RecyclerView.ViewHolder(itemView) {

        private val tvTitle: TextView = itemView.findViewById(R.id.tvRecipeTitle)

        fun bind(recipe: Recipe) {
            tvTitle.text = recipe.title
            itemView.setOnClickListener { onClick(recipe) }
        }
    }
}
