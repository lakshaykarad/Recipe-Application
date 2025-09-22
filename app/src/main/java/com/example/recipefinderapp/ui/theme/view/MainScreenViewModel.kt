package com.example.recipefinderapp.ui.theme.view

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recipefinderapp.Data.Retrofit.Meal
import com.example.recipefinderapp.Retrofit.MealRepository
import kotlinx.coroutines.launch

class MainScreenViewModel(private val repository: MealRepository) : ViewModel() {
    var recipes by mutableStateOf<List<Meal>>(emptyList())
    private set

    fun fetchRecipes(query: String){
        viewModelScope.launch {
            val result = repository.searchMeals(query)
            recipes = result?:emptyList()
        }
    }

}
