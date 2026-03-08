package fr.isen.becassematteo.thegreatestcocktailapp

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailCocktailScreen(
    cocktailId: String?,
    title: String = "", // Titre personnalisable en haut
    showRefresh: Boolean = false, // Afficher ou non le bouton rafraîchir
    onRefreshClick: () -> Unit = {},
    onBackClick: (() -> Unit)? = null
) {
    val context = LocalContext.current
    var isFavorite by remember { mutableStateOf(false) }

    val darkPurpleBackground = Color.Black // Fond totalement noir
    val cardBackground = Color(0xFF1C1C1E) // Cartes gris foncé

    val cocktail = FakeDatabase.cocktails.find { it.id == cocktailId }

    if (cocktail == null) {
        Box(modifier = Modifier.fillMaxSize().background(darkPurpleBackground), contentAlignment = Alignment.Center) {
            Text("Cocktail introuvable", color = Color.White)
        }
        return
    }

    Scaffold(
        containerColor = darkPurpleBackground, // Fond de l'écran en violet foncé
        topBar = {
            TopAppBar(
                title = { Text(text = title, color = Color.White, fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent), // Barre transparente pour voir le fond
                navigationIcon = {
                    if (onBackClick != null) {
                        IconButton(onClick = onBackClick) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Retour", tint = Color.White)
                        }
                    }
                },
                actions = {
                    if (showRefresh) {
                        // Le fameux bouton pour changer de cocktail !
                        IconButton(onClick = onRefreshClick) {
                            Icon(Icons.Default.Refresh, contentDescription = "Rafraîchir", tint = Color.White)
                        }
                    }
                    IconButton(onClick = {
                        isFavorite = !isFavorite
                        val msg = if (isFavorite) "Ajouté aux favoris" else "Retiré"
                        Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
                    }) {
                        Icon(
                            imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = "Favori",
                            tint = if (isFavorite) Color.White else Color.LightGray // Icône blanche/grise
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(20.dp))

            Image(
                painter = painterResource(id = R.drawable.cocktail),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(220.dp).clip(CircleShape)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(text = cocktail.name, fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color.White)

            Spacer(modifier = Modifier.height(16.dp))

            // Les Tags (Style maquette)
            Row {
                SuggestionChip(
                    onClick = { },
                    label = { Text(cocktail.category, color = Color.White) },
                    colors = SuggestionChipDefaults.suggestionChipColors(containerColor = Color(0xFF4B60A3)),
                    border = null
                )
                Spacer(modifier = Modifier.width(8.dp))
                val alcoolText = if (cocktail.isAlcoholic) "Alcoholic" else "Non alcoholic"
                SuggestionChip(
                    onClick = { },
                    label = { Text(alcoolText, color = Color.White) },
                    colors = SuggestionChipDefaults.suggestionChipColors(containerColor = Color(0xFF457355)),
                    border = null
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(imageVector = Icons.Default.Info, contentDescription = null, modifier = Modifier.size(16.dp), tint = Color.LightGray)
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = cocktail.glass, fontSize = 14.sp, color = Color.LightGray)
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Carte des ingrédients
            Card(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = cardBackground)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Info, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = "Ingrédients", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = Color.White)
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    cocktail.ingredients.forEach { ingredient ->
                        Text("• $ingredient", color = Color.White, modifier = Modifier.padding(vertical = 4.dp))
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Carte de la recette
            Card(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = cardBackground)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(text = "Recette", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = Color.White)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = cocktail.recipe, color = Color.LightGray, lineHeight = 24.sp)
                }
            }
            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}