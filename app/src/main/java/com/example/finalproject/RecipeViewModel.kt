package com.example.finalproject
import androidx.lifecycle.ViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData

class RecipeViewModel : ViewModel() {

    private val recipeList = mutableListOf<Recipe>()

    private val _recipes = MutableLiveData<List<Recipe>>()

    val recipes: LiveData<List<Recipe>> = _recipes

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
                "Creamy Pasta",
                "Dinner",
                "Pasta with creamy sauce",
                "Pasta, cream, garlic, parmesan",
                "Boil the pasta, prepare the sauce and mix."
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

        _recipes.value = recipeList.toList()
    }

    fun addRecipe(recipe: Recipe) {
        recipeList.add(recipe)
        _recipes.value = recipeList.toList()
    }
}