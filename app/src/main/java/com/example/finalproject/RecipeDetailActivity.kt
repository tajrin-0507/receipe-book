package com.example.finalproject

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.finalproject.databinding.ActivityRecipeDetailBinding

class RecipeDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRecipeDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityRecipeDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val name = intent.getStringExtra("name") ?: ""
        val category = intent.getStringExtra("category") ?: ""
        val description = intent.getStringExtra("description") ?: ""
        val ingredients = intent.getStringExtra("ingredients") ?: ""
        val steps = intent.getStringExtra("steps") ?: ""

        binding.recipeNameText.text = name
        binding.recipeCategoryText.text = category
        binding.recipeDescriptionText.text = description
        binding.recipeIngredientsText.text = ingredients
        binding.recipeStepsText.text = steps

        binding.backButton.setOnClickListener {
            finish()
        }
    }
}