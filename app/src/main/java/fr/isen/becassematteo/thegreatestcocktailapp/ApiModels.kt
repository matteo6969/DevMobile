package fr.isen.becassematteo.thegreatestcocktailapp

import com.google.gson.annotations.SerializedName

// 1. Pour les requêtes qui renvoient des listes de boissons (Random et Détails)
data class DrinkResponse(
    @SerializedName("drinks") val drinks: List<DrinkDto>?
)

// Le modèle complet d'un cocktail renvoyé par l'API
data class DrinkDto(
    @SerializedName("idDrink") val idDrink: String,
    @SerializedName("strDrink") val strDrink: String,
    @SerializedName("strCategory") val strCategory: String?,
    @SerializedName("strAlcoholic") val strAlcoholic: String?,
    @SerializedName("strGlass") val strGlass: String?,
    @SerializedName("strInstructions") val strInstructions: String?,
    @SerializedName("strDrinkThumb") val strDrinkThumb: String?,

    // L'API est un peu spéciale, elle donne les ingrédients un par un
    @SerializedName("strIngredient1") val strIngredient1: String?,
    @SerializedName("strIngredient2") val strIngredient2: String?,
    @SerializedName("strIngredient3") val strIngredient3: String?,
    @SerializedName("strIngredient4") val strIngredient4: String?,
    @SerializedName("strIngredient5") val strIngredient5: String?,
    @SerializedName("strMeasure1") val strMeasure1: String?,
    @SerializedName("strMeasure2") val strMeasure2: String?,
    @SerializedName("strMeasure3") val strMeasure3: String?,
    @SerializedName("strMeasure4") val strMeasure4: String?,
    @SerializedName("strMeasure5") val strMeasure5: String?
)

// 2. Pour la requête qui renvoie la liste des catégories
data class CategoryResponse(
    @SerializedName("drinks") val drinks: List<CategoryDto>?
)

data class CategoryDto(
    @SerializedName("strCategory") val strCategory: String
)

// 3. Pour la requête qui filtre les boissons par catégorie
data class FilterResponse(
    @SerializedName("drinks") val drinks: List<FilterDto>?
)

data class FilterDto(
    @SerializedName("strDrink") val strDrink: String,
    @SerializedName("strDrinkThumb") val strDrinkThumb: String?,
    @SerializedName("idDrink") val idDrink: String
)
