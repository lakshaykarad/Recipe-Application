package com.example.recipefinderapp.Data.Room

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.recipefinderapp.Data.RecipeEntity

@Database(entities = [RecipeEntity::class], version = 1, exportSchema = false)

abstract class RecipeDatabase : RoomDatabase(){
    abstract fun getRecipeDao() : RecipeEntityDao

    companion object{
        @Volatile private var INSTANCE : RecipeDatabase?= null
        fun getDatabase(context: Context) : RecipeDatabase{
            return INSTANCE ?: synchronized(this){
                val init = Room.databaseBuilder(
                    context.applicationContext,
                    RecipeDatabase::class.java,
                    "recipe_db"
                ).build()
                INSTANCE = init
                init
            }
        }
    }
}