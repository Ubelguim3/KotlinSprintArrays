fun receiptBook2() {
    val recipe = arrayOf("Яйцо", "Масло", "Колбаса", "Помидор")
    println("Какой ингредиент Вы хотели найти?")
    val ingredient: String = readln()
    if (recipe.indexOf(ingredient) >= 0)
        println("Ингредиент $ingredient в рецепте есть")
    else println("Такого ингредиента в рецепте нет")
}

fun main() {
    receiptBook2()
}