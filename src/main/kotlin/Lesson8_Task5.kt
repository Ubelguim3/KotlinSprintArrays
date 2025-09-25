fun createRecipe() {
    println("Введите количество ингредиентов:")
    val recipeSize = readln().toInt()
    val recipe = Array(recipeSize) {""}
    println("Введите каждый ингредиент по отдельности")
    for (i in recipe.indices) {
        val ingredient = readln()
        recipe[i] = ingredient
    }
    println("Ваш рецепт состоит из следующих ингредиентов:")
    for (i in recipe)
        println(i)
}

fun main() {
    createRecipe()
}