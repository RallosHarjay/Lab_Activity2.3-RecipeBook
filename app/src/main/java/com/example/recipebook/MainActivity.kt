package com.example.recipebook

import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.recipebook.models.*

class MainActivity : AppCompatActivity() {

    private lateinit var recipeAdapter: RecipeAdapter
    private val recipes = mutableListOf<Recipe>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Sample recipes
        recipes.add(
            Recipe(
                title = "Spaghetti Bolognese",
                description = "A classic Italian pasta dish with rich meat sauce.",
                flavor = Flavor.SAVORY
            )
        )
        recipes.add(
            Recipe(
                title = "Chocolate Cake",
                description = "Rich and moist chocolate cake with frosting.",
                flavor = Flavor.SWEET
            )
        )
        recipes.add(
            Recipe(
                title = "Caesar Salad",
                description = "Crisp romaine lettuce with creamy Caesar dressing.",
                flavor = Flavor.SAVORY
            )
        )

        recipeAdapter = RecipeAdapter(onRecipeClick = { recipe ->
            AlertDialog.Builder(this)
                .setTitle(recipe.title)
                .setMessage(recipe.description)
                .setPositiveButton("OK", null)
                .show()
        })

        val recyclerView: RecyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = recipeAdapter

        updateList()

        // Swipe to delete
        val itemTouchHelper = ItemTouchHelper(object : ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT) {
            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ) = false

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                val item = recipeAdapter.getItem(viewHolder.adapterPosition)
                if (item is ListItem.RecipeItem) {
                    recipes.remove(item.recipe)
                    updateList()
                }
            }
        })
        itemTouchHelper.attachToRecyclerView(recyclerView)
    }

    private fun updateList() {
        val items = mutableListOf<ListItem>()

        val savoryRecipes = recipes.filter { it.flavor == Flavor.SAVORY }
        val sweetRecipes = recipes.filter { it.flavor == Flavor.SWEET }

        if (savoryRecipes.isNotEmpty()) {
            items.add(ListItem.HeaderItem("Savory"))
            items.addAll(savoryRecipes.map { ListItem.RecipeItem(it) })
        }

        if (sweetRecipes.isNotEmpty()) {
            items.add(ListItem.HeaderItem("Sweet"))
            items.addAll(sweetRecipes.map { ListItem.RecipeItem(it) })
        }

        recipeAdapter.setItems(items)
    }
}
