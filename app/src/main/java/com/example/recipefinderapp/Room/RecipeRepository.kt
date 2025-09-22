package com.example.recipefinderapp.Data.Room

import com.example.recipefinderapp.Data.RecipeEntity
import kotlinx.coroutines.flow.Flow

class RecipeRepository(private val dao : RecipeEntityDao){

    fun getAllRecipe() : Flow<List<RecipeEntity>> {
        return dao.getAllRecipes()
    }
    suspend fun insertRecipe(recipe : RecipeEntity){
          dao.insertRecipe(recipe)
    }
    suspend fun deleteRecipe(recipe : RecipeEntity){
          dao.deleterecipe(recipe)
    }

}