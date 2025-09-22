package com.example.recipefinderapp.Retrofit

import com.example.recipefinderapp.Data.Retrofit.Meal

class MealRepository(private val api : MealApi){

    suspend fun searchMeals(query: String) : List<Meal>{
        return api.searchMeals(query).meals
    }
    suspend fun getMealById(id : String) : Meal?{
        return api.getMealById(id).meals?.firstOrNull()
    }
    
}