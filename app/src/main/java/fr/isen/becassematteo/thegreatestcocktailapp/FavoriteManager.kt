package fr.isen.becassematteo.thegreatestcocktailapp

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

// L'objet allégé qu'on sauvegarde (pas besoin de toute la recette, juste id, nom, et image pour la liste)
data class FavoriteCocktail(
    val idDrink: String,
    val strDrink: String,
    val strDrinkThumb: String
)

object FavoriteManager {
    private const val PREFS_NAME = "cocktail_prefs"
    private const val FAVORITES_KEY = "favorites_list"
    private val gson = Gson()

    // 1. Lire tous les favoris
    fun getFavorites(context: Context): List<FavoriteCocktail> {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val json = prefs.getString(FAVORITES_KEY, null) ?: return emptyList()
        val type = object : TypeToken<List<FavoriteCocktail>>() {}.type
        return gson.fromJson(json, type)
    }

    // 2. Vérifier si un cocktail est en favori
    fun isFavorite(context: Context, id: String): Boolean {
        return getFavorites(context).any { it.idDrink == id }
    }

    // 3. Ajouter un favori
    fun addFavorite(context: Context, cocktail: FavoriteCocktail) {
        val favorites = getFavorites(context).toMutableList()
        if (!favorites.any { it.idDrink == cocktail.idDrink }) {
            favorites.add(cocktail)
            saveFavorites(context, favorites)
        }
    }

    // 4. Supprimer un favori
    fun removeFavorite(context: Context, id: String) {
        val favorites = getFavorites(context).toMutableList()
        favorites.removeAll { it.idDrink == id }
        saveFavorites(context, favorites)
    }

    // Outil interne pour sauvegarder
    private fun saveFavorites(context: Context, favorites: List<FavoriteCocktail>) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(FAVORITES_KEY, gson.toJson(favorites)).apply()
    }
}