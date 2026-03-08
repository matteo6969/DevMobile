package fr.isen.becassematteo.thegreatestcocktailapp

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CategoriesScreen() {
    // La liste de tes données (comme demandé dans l'énoncé)
    val categories = listOf(
        "Beer", "Cocktail", "Cocoa", "Coffee", "Shot",
        "Soft Drink", "Homemade Liqueur", "Punch / Party Drink",
        "Ordinary Drink", "Milk / Float / Shake", "Other / Unknown"
    )

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Catégories",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(16.dp)
        )

        // LazyColumn : C'est comme une Column, mais scrollable et optimisée
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp), // Espace entre les éléments
            contentPadding = PaddingValues(16.dp) // Marge autour de la liste
        ) {
            // "items" est une boucle qui crée une ligne pour chaque catégorie
            items(categories) { category ->
                CategoryItem(categoryName = category)
            }
        }
    }
}

// Un petit composant pour dessiner une ligne jolie
@Composable
fun CategoryItem(categoryName: String) {
    Card(
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                // C'est ici qu'on gérera le clic plus tard
            }
    ) {
        Text(
            text = categoryName,
            modifier = Modifier.padding(20.dp),
            fontSize = 18.sp
        )
    }
}
