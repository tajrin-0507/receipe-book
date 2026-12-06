package com.example.finalproject

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.result.ActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.finalproject.databinding.ActivityMainBinding
import kotlin.jvm.java

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: RecipeViewModel
    private lateinit var adapter: RecipeAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this).get(
            RecipeViewModel::class.java
        )

        adapter = RecipeAdapter(emptyList()) { recipe ->

            val i = Intent(this, RecipeDetailActivity::class.java)

            i.putExtra("name", recipe.name)
            i.putExtra("category", recipe.category)
            i.putExtra("description", recipe.description)
            i.putExtra("ingredients", recipe.ingredients)
            i.putExtra("steps", recipe.steps)

            startActivity(i)
        }

        binding.recyclerView.layoutManager =
            LinearLayoutManager(this)

        binding.recyclerView.adapter = adapter

        viewModel.recipes.observe(this) { recipes ->
            adapter.updateRecipes(recipes)
        }

        val startForResult = registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) { result: ActivityResult ->

            if (result.resultCode == Activity.RESULT_OK) {

                val data = result.data

                data?.let {

                    val name = it.getStringExtra("name") ?: ""
                    val category = it.getStringExtra("category") ?: ""
                    val description = it.getStringExtra("description") ?: ""
                    val ingredients = it.getStringExtra("ingredients") ?: ""
                    val steps = it.getStringExtra("steps") ?: ""

                    val recipe = Recipe(
                        name,
                        category,
                        description,
                        ingredients,
                        steps
                    )

                    viewModel.addRecipe(recipe)
                }
            }
        }

        binding.addRecipeButton.setOnClickListener {

            val i = Intent(this, AddRecipeActivity::class.java)

            startForResult.launch(i)
        }
    }
}