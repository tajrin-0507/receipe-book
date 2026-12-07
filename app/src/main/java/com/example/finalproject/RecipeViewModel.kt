package com.example.finalproject
import androidx.lifecycle.ViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData

// Manages recipe data and retains the list during screen rotation
class RecipeViewModel : ViewModel() {

    // Creates a mutable list to store recipes
    private val recipeList = mutableListOf<Recipe>()

    // Stores recipe data using MutableLiveData
    private val _recipes = MutableLiveData<List<Recipe>>()

    // Allows MainActivity to observe changes to the recipe list
    val recipes: LiveData<List<Recipe>> = _recipes

    // Initializes the recipe list with three sample recipes
    init {
        recipeList.add(
            Recipe(
                "Pancakes",
                "Breakfast",
                "Homemade pancakes",
                "Flour, milk, eggs, sugar",
                "Mix the ingredients and cook on a pan."
            )
        )

        recipeList.add(
            Recipe(
                "Chicken Pasta",
                "Dinner",
                "Pasta with cooked chicken",
                "Pasta, cheese, garlic, parmesan, chopped chicken.",
                "Boil the pasta, prepare the chopped chicken with sauce and mix. Add cheese top it off."
            )
        )

        recipeList.add(
            Recipe(
                "Chocolate Chip Cookies",
                "Dessert",
                "Homemade cookies",
                "Flour, butter, sugar, chocolate chips",
                "Mix the ingredients and bake."
            )
        )

        // Sets the initial value of LiveData to the recipe list
        _recipes.value = recipeList.toList()
    }

    // Adds a new recipe to the existing list
    fun addRecipe(recipe: Recipe) {
        recipeList.add(recipe)

        // Updates LiveData to notify MainActivity of the changes
        _recipes.value = recipeList.toList()
    }
}