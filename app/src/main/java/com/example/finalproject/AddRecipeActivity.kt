package com.example.finalproject

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.finalproject.databinding.ActivityAddRecipeBinding

/**
 * Activity that allows users to create and submit a new recipe.
 *
 * Uses ViewBinding to access the input fields and retrieves
 * the recipe information entered by the user.
 * Validates that all fields are completed before returning
 * the recipe information to the MainActivity.
 *
 * @author Tajrin Abdullah
 */
class AddRecipeActivity : AppCompatActivity() {

    /* ViewBinding for accessing the views in activity_add_recipe.xml. */
    private lateinit var binding: ActivityAddRecipeBinding

    /**
     * Initializes the activity and sets up the save recipe button.
     *
     * @param savedInstanceState Previously saved activity state, if available.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        /* Inflate the layout using ViewBinding and set it as the activity's view. */
        binding = ActivityAddRecipeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        /* Set a click listener to save the recipe when the button is clicked. */
        binding.saveRecipeButton.setOnClickListener {
            saveRecipe()
        }
    }

    /**
     * Retrieves and validates the recipe information entered by the user.
     *
     * If all fields are completed, the recipe information is passed
     * back to MainActivity through an Intent.
     * If any field is empty, a Toast message is displayed.
     */
    private fun saveRecipe() {

        /* Retrieve the text from each input field and remove extra whitespace. */
        val name = binding.recipeNameInput.text.toString().trim()
        val category = binding.recipeCategoryInput.text.toString().trim()
        val description = binding.recipeDescriptionInput.text.toString().trim()
        val ingredients = binding.recipeIngredientsInput.text.toString().trim()
        val steps = binding.recipeStepsInput.text.toString().trim()

        /* Check whether any of the input fields are empty. */
        if (name.isEmpty() || category.isEmpty() ||
            description.isEmpty() || ingredients.isEmpty() ||
            steps.isEmpty())
        {

            /* Display a short message asking the user to complete all fields. */
            Toast.makeText(this, "Please fill in all fields.",
                Toast.LENGTH_SHORT).show()

            /* Stop the method if any required information is missing. */
            return
        }

        /* Create an Intent to hold the recipe information being returned. */
        val resultIntent = Intent()

        /* Attach the recipe information as extras to the Intent. */
        resultIntent.putExtra("name", name)
        resultIntent.putExtra("category", category)
        resultIntent.putExtra("description", description)
        resultIntent.putExtra("ingredients", ingredients)
        resultIntent.putExtra("steps", steps)

        /* Set the result as successful and pass the Intent back to MainActivity. */
        setResult(Activity.RESULT_OK, resultIntent)

        /* Close this activity and return to MainActivity. */
        finish()
    }
}