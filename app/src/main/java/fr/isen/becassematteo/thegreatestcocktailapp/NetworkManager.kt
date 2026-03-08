package fr.isen.becassematteo.thegreatestcocktailapp

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

// 1. L'interface (Les routes de l'API demandées dans l'énoncé)
interface ApiService {
    @GET("random.php")
    suspend fun getRandomCocktail(): DrinkResponse

    @GET("list.php?c=list")
    suspend fun getCategories(): CategoryResponse

    @GET("filter.php")
    suspend fun getDrinksByCategory(@Query("c") category: String): FilterResponse

    @GET("lookup.php")
    suspend fun getDrinkById(@Query("i") id: String): DrinkResponse

    @GET("search.php")
    suspend fun searchCocktailsByName(@Query("s") name: String): DrinkResponse
}

// 2. Le Manager Réseau (L'objet qui gère la connexion)
object NetworkManager {
    private const val BASE_URL = "https://www.thecocktaildb.com/api/json/v1/1/"

    // L'outil Retrofit préconfiguré
    val api: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create()) // On utilise Gson pour parser
            .build()
            .create(ApiService::class.java)
    }
}