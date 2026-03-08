package fr.isen.becassematteo.thegreatestcocktailapp

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.* // IMPORTANT : Pour remember et mutableStateOf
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
fun DetailCocktailScreen() {
    val context = LocalContext.current

    // --- NOUVEAU : On crée des variables d'état ---
    // isFavorite : retient si le cœur est coché (true) ou vide (false)
    var isFavorite by remember { mutableStateOf(false) }

    // isAlcoholFree : retient si on veut la version sans alcool
    var isAlcoholFree by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("The Greatest Cocktail") },
                actions = {
                    // --- NOUVEAU : Logique du bouton Favori ---
                    IconButton(onClick = {
                        isFavorite = !isFavorite // On inverse l'état (vrai devient faux, et inversement)

                        // On affiche un message différent selon l'état
                        val message = if (isFavorite) "Ajouté aux favoris !" else "Retiré des favoris."
                        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                    }) {
                        // On change l'icône et la couleur selon l'état
                        Icon(
                            imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = "Favori",
                            tint = if (isFavorite) Color.Red else Color.Black // Rouge si favori, Noir sinon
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
                contentDescription = "Image du cocktail",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(200.dp)
                    .clip(CircleShape)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Cocktail Sexy",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            // --- NOUVEAU : Les Tags interactifs ---
            Row {
                SuggestionChip(onClick = { }, label = { Text("Other / Unknown") })

                Spacer(modifier = Modifier.width(8.dp))

                // Bouton "Sans Alcool" qui change de couleur quand on clique
                FilterChip(
                    selected = isAlcoholFree,
                    onClick = { isAlcoholFree = !isAlcoholFree }, // Inverse l'état alcool
                    label = { Text("Non alcoholic") },
                    leadingIcon = if (isAlcoholFree) {
                        { Icon(Icons.Default.Favorite, contentDescription = null, modifier = Modifier.size(12.dp)) }
                    } else null
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // --- NOUVEAU : Liste dynamique selon l'état isAlcoholFree ---
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.LightGray.copy(alpha = 0.3f))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = "Ingrédients", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    Spacer(modifier = Modifier.height(8.dp))

                    if (isAlcoholFree) {
                        // Affiche ceci si le bouton "Non alcoholic" est activé
                        Text("- Jus de fraise : 1 cup")
                        Text("- Limonade : 1 cup")
                        Text("- Glaçons : Beaucoup")
                    } else {
                        // Affiche ceci sinon (version normale)
                        Text("- Vodka : 1 cup")
                        Text("- Redbull : 1 cup")
                        Text("- Glaçons : As needed")
                    }
                }
            }
        }
    }
}