package fr.isen.becassematteo.thegreatestcocktailapp

import com.google.gson.annotations.SerializedName

data class DrinkResponse(
    @SerializedName("drinks") val drinks: List<DrinkDto>?
)

data class DrinkDto(
    @SerializedName("idDrink") val idDrink: String,
    @SerializedName("strDrink") val strDrink: String,
    @SerializedName("strCategory") val strCategory: String?,
    @SerializedName("strAlcoholic") val strAlcoholic: String?,
    @SerializedName("strGlass") val strGlass: String?,
    @SerializedName("strInstructions") val strInstructions: String?,
    @SerializedName("strDrinkThumb") val strDrinkThumb: String?,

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

data class CategoryResponse(
    @SerializedName("drinks") val drinks: List<CategoryDto>?
)

data class CategoryDto(
    @SerializedName("strCategory") val strCategory: String
)

data class FilterResponse(
    @SerializedName("drinks") val drinks: List<FilterDto>?
)

data class FilterDto(
    @SerializedName("strDrink") val strDrink: String,
    @SerializedName("strDrinkThumb") val strDrinkThumb: String?,
    @SerializedName("idDrink") val idDrink: String
)
