package com.example.recipefinderapp.Data.Retrofit

data class MealResponse(
    val meals : List<Meal>
)

data class Meal(
    // id name category area/country image instrucations
    val idMeal: String,
    val strMeal : String,
    val strCategory : String,
    val strArea : String,
    val strInstructions : String,
    val strMealThumb : String
)