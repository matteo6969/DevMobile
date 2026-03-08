package fr.isen.becassematteo.thegreatestcocktailapp

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CategoriesScreen(onCategoryClick: (String) -> Unit) {
    val categories = listOf("Beer", "Cocktail", "Cocoa", "Coffee", "Shot", "Soft Drink", "Homemade Liqueur", "Punch / Party Drink", "Ordinary Drink", "Milk / Float / Shake", "Other / Unknown")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black) // Fond noir absolu
    ) {
        // Gros titre façon Apple
        Text(
            text = "Menu",
            fontSize = 34.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier.padding(start = 24.dp, top = 40.dp, bottom = 20.dp)
        )

        LazyColumn(
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(categories) { category ->
                Card(
                    shape = RoundedCornerShape(20.dp), // Arrondis très doux
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1C1E)), // Gris foncé iOS
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onCategoryClick(category) }
                ) {
                    Row(
                        modifier = Modifier.padding(20.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(text = category, fontSize = 18.sp, color = Color.White, fontWeight = FontWeight.Medium)
                        // La petite flèche iOS
                        Icon(Icons.Default.KeyboardArrowRight, contentDescription = null, tint = Color.Gray)
                    }
                }
            }
        }
    }
}