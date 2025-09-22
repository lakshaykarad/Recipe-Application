package com.example.recipefinderapp

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.recipefinderapp.Retrofit.MealApi
import com.example.recipefinderapp.Retrofit.MealRepository
import com.example.recipefinderapp.ui.theme.RecipeFinderAppTheme
import com.example.recipefinderapp.ui.theme.view.DetailScreen
import com.example.recipefinderapp.ui.theme.view.DetailScreenViewModel
import com.example.recipefinderapp.ui.theme.view.MainScreenViewModel
import com.example.recipefinderapp.ui.theme.view.RecipeItem
import com.example.recipefinderapp.ui.theme.view.RecipeItemList

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Setup repository and factory
        val api = MealApi.create()
        val repository = MealRepository(api)
        val viewModelFactory = ViewModelFactory(repository)

        enableEdgeToEdge()
        setContent {
            RecipeAppNavigator(viewModelFactory)
        }
    }
}

@Composable
fun RecipeAppNavigator(viewModelFactory: ViewModelFactory) {
    // 1. Create a NavController
    val navController = rememberNavController()

    // 2. Create a NavHost to define the navigation graph
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        // Home Screen Route
        composable(Screen.Home.route) {
            val mainViewModel: MainScreenViewModel = viewModel(factory = viewModelFactory)
            // Fetch initial recipes (e.g., chicken)
            mainViewModel.fetchRecipes("chicken")

            RecipeItemList(
                viewModel = mainViewModel,
                onRecipeClick = { mealId ->
                    // 3. Navigate to the detail screen, passing the meal ID
                    navController.navigate(Screen.Detail.createRoute(mealId))
                }
            )
        }

        // Detail Screen Route with mealId argument
        composable(
            route = Screen.Detail.route,
            arguments = listOf(navArgument("mealId") { type = NavType.StringType })
        ) { backStackEntry ->
            // 4. Retrieve the mealId from the arguments
            val mealId = backStackEntry.arguments?.getString("mealId")

            if (mealId != null) {
                val detailViewModel: DetailScreenViewModel = viewModel(factory = viewModelFactory)
                // Fetch the recipe details using the ID
                detailViewModel.getDetaildScreen(mealId)

                DetailScreen(viewModel = detailViewModel)
            }
        }
    }
}