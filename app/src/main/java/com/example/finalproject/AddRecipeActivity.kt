package com.example.finalproject

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.finalproject.databinding.ActivityAddRecipeBinding

class AddRecipeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddRecipeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityAddRecipeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Returns to the home screen without saving a recipe
        binding.backButton.setOnClickListener {
            finish()
        }

        binding.saveRecipeButton.setOnClickListener {
            saveRecipe()
        }
    }

    private fun saveRecipe() {

        val name = binding.recipeNameInput.text.toString().trim()
        val category = binding.recipeCategoryInput.text.toString().trim()
        val description = binding.recipeDescriptionInput.text.toString().trim()
        val ingredients = binding.recipeIngredientsInput.text.toString().trim()
        val steps = binding.recipeStepsInput.text.toString().trim()

        if (
            name.isEmpty() ||
            category.isEmpty() ||
            description.isEmpty() ||
            ingredients.isEmpty() ||
            steps.isEmpty()
        ) {
            Toast.makeText(
                this,
                "Please fill in all fields.",
                Toast.LENGTH_SHORT
            ).show()

            return
        }

        val resultIntent = Intent()

        resultIntent.putExtra("name", name)
        resultIntent.putExtra("category", category)
        resultIntent.putExtra("description", description)
        resultIntent.putExtra("ingredients", ingredients)
        resultIntent.putExtra("steps", steps)

        setResult(Activity.RESULT_OK, resultIntent)

        finish()
    }
}