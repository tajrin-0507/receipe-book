package com.example.finalproject

// Data class that defines the information stored for each recipe
data class Recipe(
    val name: String,          // Name of the recipe
    val category: String,      // Category of the recipe
    val description: String,   // Brief description of the recipe
    val ingredients: String,   // Ingredients needed for the recipe
    val steps: String          // Step-by-step cooking instructions
)