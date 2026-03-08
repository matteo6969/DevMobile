package fr.isen.becassematteo.thegreatestcocktailapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import fr.isen.becassematteo.thegreatestcocktailapp.ui.theme.TheGreatestCocktailAppTheme
import fr.isen.becassematteo.thegreatestcocktailapp.DetailCocktailScreen
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TheGreatestCocktailAppTheme {
                // Création du contrôleur de navigation
                val navController = rememberNavController()

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    // Barre de navigation en bas (Optionnel mais pratique pour tester)
                    bottomBar = {
                        NavigationBar {
                            NavigationBarItem(
                                selected = false,
                                onClick = { navController.navigate("random") },
                                icon = { Icon(Icons.Default.Home, contentDescription = null) },
                                label = { Text("Random") }
                            )
                            NavigationBarItem(
                                selected = false,
                                onClick = { navController.navigate("list") },
                                icon = { Icon(Icons.Default.List, contentDescription = null) },
                                label = { Text("List") }
                            )
                        }
                    }
                ) { innerPadding ->
                    // LE NAVHOST : C'est ici qu'on définit les routes
                    NavHost(
                        navController = navController,
                        startDestination = "random", // L'écran de démarrage
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        // Écran 1 : Ton écran de cocktail (Random)
                        composable("random") {
                            DetailCocktailScreen()
                        }

                        // Écran 2 : Ta nouvelle liste (List)
                        composable("list") {
                            CategoriesScreen()
                        }

                        // Écran 3 : Favoris (demandé dans l'énoncé)
                        composable("favorites") {
                            // Juste un texte pour l'instant
                            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                Text("Page Favoris (À faire)")
                            }
                        }
                    }
                }
            }
        }
    }
}