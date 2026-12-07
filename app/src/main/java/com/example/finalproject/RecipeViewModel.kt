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

        _recipes.value = recipeList.toList()
    }

    fun addRecipe(recipe: Recipe) {
        recipeList.add(recipe)
        _recipes.value = recipeList.toList()
    }
}