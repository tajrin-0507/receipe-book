package com.example.finalproject

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.finalproject.databinding.RecipeItemBinding

// Connects the recipe list to the RecyclerView
class RecipeAdapter(
    private var recipes: List<Recipe>,
    private val onItemClick: (Recipe) -> Unit
) : RecyclerView.Adapter<RecipeAdapter.RecipeViewHolder>() {

    // Holds the views for each individual recipe
    class RecipeViewHolder(val binding: RecipeItemBinding) :
        RecyclerView.ViewHolder(binding.root)

    // Creates the layout for each recipe in the RecyclerView
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RecipeViewHolder {

        // Initializes ViewBinding for the recipe item layout
        val binding = RecipeItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return RecipeViewHolder(binding)
    }

    // Displays the recipe information in each row
    override fun onBindViewHolder(
        holder: RecipeViewHolder,
        position: Int
    ) {

        // Retrieves the recipe at the current position
        val recipe = recipes[position]

        // Displays the recipe name and category
        holder.binding.recipeName.text = recipe.name
        holder.binding.recipeCategory.text = recipe.category

        // Rotate through the three recipe card backgrounds
        val cardBackgrounds = listOf(
            R.drawable.recipe_card_1,
            R.drawable.recipe_card_2,
            R.drawable.recipe_card_3
        )

        // Assigns a background based on the position of the recipe
        holder.binding.root.setBackgroundResource(
            cardBackgrounds[position % cardBackgrounds.size]
        )

        // Handles the selection of an individual recipe
        holder.binding.root.setOnClickListener {
            onItemClick(recipe)
        }
    }

    // Returns the total number of recipes in the list
    override fun getItemCount(): Int {
        return recipes.size
    }

    // Updates the recipe list and refreshes the RecyclerView
    fun updateRecipes(newRecipes: List<Recipe>) {
        recipes = newRecipes
        notifyDataSetChanged()
    }
}