package com.example.recipefinderapp.Data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "recipes")
data class RecipeEntity(
    @PrimaryKey(autoGenerate = false)  val id : String,
    val name : String,
    val description : String,
    val imageURL : String
)