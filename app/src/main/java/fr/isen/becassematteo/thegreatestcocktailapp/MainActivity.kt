package fr.isen.becassematteo.thegreatestcocktailapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import fr.isen.becassematteo.thegreatestcocktailapp.ui.theme.TheGreatestCocktailAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TheGreatestCocktailAppTheme {
                // Le chef d'orchestre de la navigation
                val navController = rememberNavController()
                val appleSurface = Color(0xFF1C1C1E)
                val appleIconSelected = Color.White
                val appleIconUnselected = Color.Gray

                Scaffold(
                    containerColor = Color.Black, // Le fond global de l'application
                    bottomBar = {
                        // On crée une barre flottante arrondie
                        NavigationBar(
                            modifier = Modifier
                                .padding(horizontal = 24.dp, vertical = 16.dp) // La détache des bords
                                .clip(RoundedCornerShape(30.dp)), // La coupe en pilule
                            containerColor = appleSurface,
                            tonalElevation = 0.dp
                        ) {
                            NavigationBarItem(
                                selected = false,
                                onClick = { navController.navigate("random") },
                                icon = { Icon(Icons.Default.Home, contentDescription = "Accueil") },
                                label = { Text("Accueil") },
                                colors = NavigationBarItemDefaults.colors(
                                    unselectedIconColor = appleIconUnselected, unselectedTextColor = appleIconUnselected,
                                    selectedIconColor = appleIconSelected, selectedTextColor = appleIconSelected,
                                    indicatorColor = Color.Transparent // Enlève la bulle moche par défaut
                                )
                            )
                            NavigationBarItem(
                                selected = false,
                                onClick = { navController.navigate("list") },
                                icon = { Icon(Icons.Default.List, contentDescription = "Menu") },
                                label = { Text("Menu") },
                                colors = NavigationBarItemDefaults.colors(
                                    unselectedIconColor = appleIconUnselected, unselectedTextColor = appleIconUnselected,
                                    selectedIconColor = appleIconSelected, selectedTextColor = appleIconSelected,
                                    indicatorColor = Color.Transparent
                                )
                            )
                            NavigationBarItem(
                                selected = false,
                                onClick = { navController.navigate("search") },
                                icon = { Icon(Icons.Default.Search, contentDescription = "Recherche") },
                                label = { Text("Rechercher") },
                                colors = NavigationBarItemDefaults.colors(
                                    unselectedIconColor = appleIconUnselected, unselectedTextColor = appleIconUnselected,
                                    selectedIconColor = appleIconSelected, selectedTextColor = appleIconSelected,
                                    indicatorColor = Color.Transparent
                                )
                            )
                            NavigationBarItem(
                                selected = false,
                                onClick = { navController.navigate("favorites") },
                                icon = { Icon(Icons.Default.Favorite, contentDescription = "Favoris") },
                                label = { Text("Favoris") },
                                colors = NavigationBarItemDefaults.colors(
                                    unselectedIconColor = appleIconUnselected, unselectedTextColor = appleIconUnselected,
                                    selectedIconColor = appleIconSelected, selectedTextColor = appleIconSelected,
                                    indicatorColor = Color.Transparent
                                )
                            )
                        }
                    }
                ) { innerPadding ->
                    // LE NAVHOST
                    NavHost(
                        navController = navController,
                        startDestination = "random",
                        modifier = Modifier.padding(innerPadding)
                    ) {

                        // Page 1 : L'écran Accueil (Cocktail aléatoire via API)
                        composable("random") {
                            // Ce compteur va forcer l'API à se relancer quand on clique sur rafraîchir
                            var refreshTrigger by remember { mutableStateOf(0) }

                            DetailCocktailScreen(
                                cocktailId = "random_cocktail", // Mot clé spécial
                                title = "The Greatest Cocktail App",
                                showRefresh = true,
                                onRefreshClick = { refreshTrigger++ }, // Fait +1, ce qui relance l'API !
                                onBackClick = null,
                                refreshTrigger = refreshTrigger
                            )
                        }

                        // Page 2 : La liste des catégories
                        composable("list") {
                            CategoriesScreen(onCategoryClick = { categoryClicked ->
                                // LE CORRECTIF EST ICI : On "encode" le texte pour cacher les "/"
                                // "Other / Unknown" va devenir "Other+%2F+Unknown"
                                val encodedCategory = java.net.URLEncoder.encode(categoryClicked, "UTF-8")
                                navController.navigate("drinks/$encodedCategory")
                            })
                        }

                        // Page 3 : La liste des boissons d'une catégorie
                        composable(
                            route = "drinks/{categoryName}",
                            arguments = listOf(navArgument("categoryName") { type = NavType.StringType })
                        ) { backStackEntry ->
                            // On récupère le texte encodé ("Other+%2F+Unknown")
                            val encodedCategory = backStackEntry.arguments?.getString("categoryName") ?: "Unknown"

                            // LE CORRECTIF EST ICI : On "décode" le texte pour retrouver le vrai nom ("Other / Unknown")
                            val category = java.net.URLDecoder.decode(encodedCategory, "UTF-8")

                            DrinksListScreen(
                                categoryName = category,
                                onDrinkClick = { drinkId ->
                                    navController.navigate("detail/$drinkId")
                                }
                            )
                        }

                        // Page 4 : L'écran détail CLASSIQUE
                        composable(
                            route = "detail/{cocktailId}",
                            arguments = listOf(navArgument("cocktailId") { type = NavType.StringType })
                        ) { backStackEntry ->
                            val cocktailId = backStackEntry.arguments?.getString("cocktailId")

                            DetailCocktailScreen(
                                cocktailId = cocktailId,
                                title = "",
                                showRefresh = false,
                                onBackClick = { navController.popBackStack() }
                            )
                        }
                        // NOUVELLE PAGE : L'écran de recherche
                        composable("search") {
                            SearchScreen(
                                onDrinkClick = { drinkId ->
                                    navController.navigate("detail/$drinkId")
                                }
                            )
                        }
                        // Page 5 : L'écran des Favoris
                        composable("favorites") {
                            FavoritesScreen(
                                onDrinkClick = { drinkId ->
                                    navController.navigate("detail/$drinkId")
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}