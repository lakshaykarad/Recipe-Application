package com.example.recipefinderapp.ui.theme.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.room.util.newStringBuilder
import coil.compose.rememberAsyncImagePainter
import com.example.recipefinderapp.Data.Retrofit.Meal


@Composable
fun RecipeItemList(
    viewModel: MainScreenViewModel,
    onRecipeClick: (String) -> Unit // navigate to detail screen

) {
    val recipes = viewModel.recipes

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(12.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            Text(
                text = "Recipes",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp,
                    fontSize = 30.sp
                ),
                color = Color.Black
            )
        }
        LazyColumn {
            items(
                items = recipes,
                key = { it.idMeal }
            ) { meal ->
                RecipeItem(
                    meal = meal,
                    onClick = { id -> onRecipeClick(id) }
                )
                Spacer(modifier = Modifier.height(4.dp))
            }
        }
    }
}


@Composable
fun RecipeItem(
    meal: Meal,
    onClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(4.dp)
            .clickable { onClick(meal.idMeal) },
        elevation = CardDefaults.elevatedCardElevation(4.dp),
        shape = RoundedCornerShape(4.dp)

    ) {
        Row(
            modifier = Modifier.padding(12.dp)
        ) {

            val imageUrl = meal.strMealThumb ?: ""
            Image(
                painter = rememberAsyncImagePainter(imageUrl),
                contentDescription = meal.strMeal,
                modifier = Modifier
                    .size(100.dp)
                    .clip(MaterialTheme.shapes.medium),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.height(4.dp))
            Column(
                modifier = Modifier.padding(12.dp)
            ) {
                Text(
                    text = meal.strMeal,
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(top =5.dp),
                    maxLines = 1,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = meal.strInstructions?.take(100)?.plus("...") ?: "",
                    style = MaterialTheme.typography.labelMedium,
                    maxLines = 2,
                    modifier = Modifier.padding(bottom = 5.dp),
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
