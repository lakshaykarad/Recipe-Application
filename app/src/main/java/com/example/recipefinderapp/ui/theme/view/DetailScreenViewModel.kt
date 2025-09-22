package com.example.recipefinderapp.ui.theme.view

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recipefinderapp.Data.Retrofit.Meal
import com.example.recipefinderapp.Retrofit.MealRepository
import kotlinx.coroutines.launch

class DetailScreenViewModel(private val repository: MealRepository) : ViewModel() {

    var recipe by mutableStateOf <Meal?>(null)
        private set

    fun getDetaildScreen(id : String) {
        viewModelScope.launch {
            val result = repository.getMealById(id)
            recipe = result
        }
    }
}