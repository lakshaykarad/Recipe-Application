package com.example.recipefinderapp.Data.Room

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.recipefinderapp.Data.RecipeEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface RecipeEntityDao{
    @Insert
    suspend fun insertRecipe(recipeEntity: RecipeEntity)
    @Delete
    suspend fun deleterecipe(recipeEntity: RecipeEntity)
    @Query("SELECT * FROM recipes")
    fun getAllRecipes() : Flow<List<RecipeEntity>>
    @Query("SELECT * FROM recipes WHERE id = :id LIMIT 1")
    fun getRecipeById(id : String) : Flow<RecipeEntity>
}