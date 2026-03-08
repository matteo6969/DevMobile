package fr.isen.becassematteo.thegreatestcocktailapp

data class Cocktail(
    val id: String,
    val name: String,
    val category: String,
    val glass: String,
    val isAlcoholic: Boolean,
    val ingredients: List<String>,
    val recipe: String
)

object FakeDatabase {
    val cocktails = listOf(
        Cocktail("1", "Yoghurt Cooler", "Other / Unknown", "Highball Glass", false, listOf("Yoghurt : 1 cup", "Fruit : 1 cup", "Ice : As needed"), "1. Place the yoghurt and fruit in a blender.\n2. Blend until smooth.\n3. Add ice and blend again."),
        Cocktail("2", "Mojito", "Cocktail", "Highball glass", true, listOf("Rhum blanc : 5 cl", "Menthe", "Sucre", "Eau gazeuse"), "1. Écraser la menthe.\n2. Ajouter le rhum et des glaçons.\n3. Compléter avec l'eau gazeuse."),
        Cocktail("3", "Chocolat Chaud", "Cocoa", "Mug", false, listOf("Lait", "Cacao en poudre", "Sucre"), "1. Faire chauffer le lait.\n2. Ajouter le cacao et le sucre."),
        Cocktail("4", "Bière Blonde", "Beer", "Pint glass", true, listOf("Bière blonde : 50 cl"), "1. Pencher le verre à 45 degrés.\n2. Verser doucement.\n3. Servir bien frais."),
        Cocktail("5", "Irish Coffee", "Coffee", "Irish coffee glass", true, listOf("Café chaud", "Whiskey", "Crème fraîche", "Sucre"), "1. Mélanger café, whiskey et sucre.\n2. Ajouter délicatement la crème sur le dessus."),
        Cocktail("6", "Tequila Paf", "Shot", "Shot glass", true, listOf("Tequila : 3 cl", "Sel", "Citron"), "1. Lécher le sel.\n2. Boire le shot.\n3. Mordre le citron."),
        Cocktail("7", "Virgin Mojito", "Soft Drink", "Highball glass", false, listOf("Menthe", "Sirop de canne", "Limonade", "Citron vert"), "1. Écraser la menthe et le citron.\n2. Ajouter la limonade et la glace."),
        Cocktail("8", "Limoncello", "Homemade Liqueur", "Cordial glass", true, listOf("Zestes de citron", "Alcool à 90°", "Sucre", "Eau"), "1. Faire macérer les zestes.\n2. Mélanger avec le sirop froid."),
        Cocktail("9", "Planteur", "Punch / Party Drink", "Punch bowl", true, listOf("Rhum", "Jus d'orange", "Jus de goyave", "Sirop"), "1. Tout mélanger dans un grand saladier.\n2. Laisser reposer au frais."),
        Cocktail("10", "Gin Tonic", "Ordinary Drink", "Highball glass", true, listOf("Gin : 4 cl", "Tonic : 8 cl", "Glaçons"), "1. Verser le gin sur les glaçons.\n2. Compléter doucement avec le tonic."),
        Cocktail("11", "Milkshake Vanille", "Milk / Float / Shake", "Highball glass", false, listOf("Lait", "Glace vanille", "Chantilly"), "1. Mixer le lait et la glace.\n2. Ajouter la chantilly.")
    )
}