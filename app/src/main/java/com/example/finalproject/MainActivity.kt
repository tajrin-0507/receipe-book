package com.example.finalproject

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.result.ActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.finalproject.databinding.ActivityMainBinding

// Displays the home screen and handles navigation between activities
class MainActivity : AppCompatActivity() {

    // Declares ViewBinding, ViewModel and RecyclerView adapter
    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: RecipeViewModel
    private lateinit var adapter: RecipeAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initializes ViewBinding to access the views in the layout
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Initializes the ViewModel to manage recipe data
        viewModel = ViewModelProvider(this)[RecipeViewModel::class.java]

        // Initializes the adapter and handles recipe selection
        adapter = RecipeAdapter(emptyList()) { recipe ->

            // Creates an explicit intent to open the Recipe Detail activity
            val i = Intent(this, RecipeDetailActivity::class.java)

            // Passes the selected recipe information to the detail activity
            i.putExtra("name", recipe.name)
            i.putExtra("category", recipe.category)
            i.putExtra("description", recipe.description)
            i.putExtra("ingredients", recipe.ingredients)
            i.putExtra("steps", recipe.steps)

            startActivity(i)
        }

        // Sets up the RecyclerView to display recipes in a vertical list
        binding.recyclerView.layoutManager =
            LinearLayoutManager(this)

        binding.recyclerView.adapter = adapter

        // Observes LiveData and updates the RecyclerView when the recipe list changes
        viewModel.recipes.observe(this) { recipes ->
            adapter.updateRecipes(recipes)
        }

        // Receives the recipe information returned from the Add Recipe activity
        val startForResult = registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) { result: ActivityResult ->

            // Checks if the recipe was successfully saved
            if (result.resultCode == RESULT_OK) {

                val data = result.data

                data?.let {

                    // Retrieves the recipe information from the returned intent
                    val name = it.getStringExtra("name") ?: ""
                    val category = it.getStringExtra("category") ?: ""
                    val description = it.getStringExtra("description") ?: ""
                    val ingredients = it.getStringExtra("ingredients") ?: ""
                    val steps = it.getStringExtra("steps") ?: ""

                    // Creates a new Recipe object using the returned information
                    val recipe = Recipe(
                        name,
                        category,
                        description,
                        ingredients,
                        steps
                    )

                    // Adds the new recipe to the ViewModel
                    viewModel.addRecipe(recipe)
                }
            }
        }

        // Opens the Add Recipe activity when the button is clicked
        binding.addRecipeButton.setOnClickListener {

            val i = Intent(this, AddRecipeActivity::class.java)

            startForResult.launch(i)
        }
    }
}