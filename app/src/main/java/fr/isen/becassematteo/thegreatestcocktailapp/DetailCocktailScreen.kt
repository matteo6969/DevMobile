package fr.isen.becassematteo.thegreatestcocktailapp

import android.widget.Toast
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage // NOUVEAU : Pour les images internet

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailCocktailScreen(
    cocktailId: String?,
    title: String = "",
    showRefresh: Boolean = false,
    onRefreshClick: () -> Unit = {},
    onBackClick: (() -> Unit)? = null,
    refreshTrigger: Int = 0 // Permet de forcer le rechargement sur la page d'accueil
) {
    val context = LocalContext.current
    var isFavorite by remember { mutableStateOf(false) }

    // NOUVEAU : On gère les vraies données de l'API
    var cocktail by remember { mutableStateOf<DrinkDto?>(null) }
    var isLoading by remember { mutableStateOf(true) } // Roue de chargement

    // L'appel internet se fait ici en arrière-plan
    LaunchedEffect(cocktailId, refreshTrigger) {
        isLoading = true
        try {
            val response = if (cocktailId == "random_cocktail" || cocktailId == null) {
                NetworkManager.api.getRandomCocktail()
            } else {
                NetworkManager.api.getDrinkById(cocktailId)
            }
            cocktail = response.drinks?.firstOrNull()
            if (cocktail != null) {
                isFavorite = FavoriteManager.isFavorite(context, cocktail!!.idDrink)
            }
        } catch (e: Exception) {
            e.printStackTrace() // S'il y a un bug internet, on l'écrit dans les logs
        } finally {
            isLoading = false
        }
    }

    val darkPurpleBackground = Color.Black
    val cardBackground = Color(0xFF1C1C1E)

    Scaffold(
        containerColor = darkPurpleBackground,
        topBar = {
            TopAppBar(
                title = { Text(text = title, color = Color.White, fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent),
                navigationIcon = {
                    if (onBackClick != null) {
                        IconButton(onClick = onBackClick) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Retour", tint = Color.White)
                        }
                    }
                },
                actions = {
                    if (showRefresh) {
                        IconButton(onClick = onRefreshClick) {
                            Icon(Icons.Default.Refresh, contentDescription = "Rafraîchir", tint = Color.White)
                        }
                    }

                    IconButton(onClick = {
                        if (cocktail != null) {
                            if (isFavorite) {
                                // Si c'est déjà un favori, on le retire de la mémoire
                                FavoriteManager.removeFavorite(context, cocktail!!.idDrink)
                            } else {
                                // Sinon on l'ajoute
                                val fav = FavoriteCocktail(cocktail!!.idDrink, cocktail!!.strDrink, cocktail!!.strDrinkThumb ?: "")
                                FavoriteManager.addFavorite(context, fav)
                            }
                            isFavorite = !isFavorite // On inverse l'état visuel du cœur
                        }
                    }) {
                        Icon(
                            imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = "Favori",
                            tint = if (isFavorite) Color.White else Color.LightGray
                        )
                    }
                }
            )
        }
    ) { innerPadding ->

        // PENDANT LE CHARGEMENT : On affiche une roue qui tourne
        if (isLoading) {
            Box(modifier = Modifier.fillMaxSize().padding(innerPadding).background(darkPurpleBackground), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = Color.White)
            }
            return@Scaffold
        }

        // SI L'API NE TROUVE RIEN
        if (cocktail == null) {
            Box(modifier = Modifier.fillMaxSize().padding(innerPadding).background(darkPurpleBackground), contentAlignment = Alignment.Center) {
                Text("Cocktail introuvable (Vérifiez internet)", color = Color.White)
            }
            return@Scaffold
        }

        // On nettoie la liste des ingrédients reçus par l'API
        val ingredientsList = listOfNotNull(
            cocktail!!.strIngredient1?.let { "$it ${cocktail!!.strMeasure1 ?: ""}" },
            cocktail!!.strIngredient2?.let { "$it ${cocktail!!.strMeasure2 ?: ""}" },
            cocktail!!.strIngredient3?.let { "$it ${cocktail!!.strMeasure3 ?: ""}" },
            cocktail!!.strIngredient4?.let { "$it ${cocktail!!.strMeasure4 ?: ""}" },
            cocktail!!.strIngredient5?.let { "$it ${cocktail!!.strMeasure5 ?: ""}" }
        ).filter { it.isNotBlank() }

        Column(
            modifier = Modifier.padding(innerPadding).fillMaxSize().verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(20.dp))

            // NOUVEAU : AsyncImage télécharge l'image depuis internet !
            AsyncImage(
                model = cocktail!!.strDrinkThumb,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(220.dp).clip(CircleShape)
            )

            Spacer(modifier = Modifier.height(24.dp))
            Text(text = cocktail!!.strDrink ?: "Inconnu", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Spacer(modifier = Modifier.height(16.dp))

            Row {
                SuggestionChip(onClick = { }, label = { Text(cocktail!!.strCategory ?: "?", color = Color.White) }, colors = SuggestionChipDefaults.suggestionChipColors(containerColor = Color(0xFF4B60A3)), border = null)
                Spacer(modifier = Modifier.width(8.dp))
                SuggestionChip(onClick = { }, label = { Text(cocktail!!.strAlcoholic ?: "?", color = Color.White) }, colors = SuggestionChipDefaults.suggestionChipColors(containerColor = Color(0xFF457355)), border = null)
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(imageVector = Icons.Default.Info, contentDescription = null, modifier = Modifier.size(16.dp), tint = Color.LightGray)
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = cocktail!!.strGlass ?: "Verre inconnu", fontSize = 14.sp, color = Color.LightGray)
            }

            Spacer(modifier = Modifier.height(32.dp))

            Card(modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp), shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = cardBackground)) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(text = "Ingrédients", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = Color.White)
                    Spacer(modifier = Modifier.height(16.dp))
                    ingredientsList.forEach { ingredient ->
                        Text("• $ingredient", color = Color.White, modifier = Modifier.padding(vertical = 4.dp))
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Card(modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp), shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = cardBackground)) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(text = "Recette", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = Color.White)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = cocktail!!.strInstructions ?: "Pas de recette fournie.", color = Color.LightGray, lineHeight = 24.sp)
                }
            }
            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}