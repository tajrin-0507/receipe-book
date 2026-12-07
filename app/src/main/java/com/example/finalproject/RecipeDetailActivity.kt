package com.example.finalproject

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.finalproject.databinding.ActivityRecipeDetailBinding

/**
 * Activity that displays the details of a selected recipe.
 *
 * Receives recipe information through an Intent and displays
 * the name, category, description, ingredients, and steps.
 * Also provides a back button to return to the previous screen.
 *
 * @author Tajrin Abdullah
 */
class RecipeDetailActivity : AppCompatActivity() {

    /* ViewBinding for accessing the views in activity_recipe_detail.xml. */
    private lateinit var binding: ActivityRecipeDetailBinding

    /**
     * Initializes the activity, retrieves the selected recipe's information,
     * and displays the information on the screen.
     *
     * @param savedInstanceState Previously saved activity state, if available.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        /* Inflate the layout using ViewBinding and set it as the activity's view. */
        binding = ActivityRecipeDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        /* Retrieve the recipe information passed through the Intent.
           The Elvis operator (?:) provides an empty string if a value is null. */
        val name = intent.getStringExtra("name") ?: ""
        val category = intent.getStringExtra("category") ?: ""
        val description = intent.getStringExtra("description") ?: ""
        val ingredients = intent.getStringExtra("ingredients") ?: ""
        val steps = intent.getStringExtra("steps") ?: ""

        /* Display the retrieved recipe information in the corresponding TextViews. */
        binding.recipeNameText.text = name
        binding.recipeCategoryText.text = category
        binding.recipeDescriptionText.text = description
        binding.recipeIngredientsText.text = ingredients
        binding.recipeStepsText.text = steps

        /* Close this activity and return to the previous screen when clicked. */
        binding.backButton.setOnClickListener {
            finish()
        }
    }
}