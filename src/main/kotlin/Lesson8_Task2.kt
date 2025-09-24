fun receiptBook() {
    val recipe = arrayOf("Яйцо","Масло","Колбаса","Помидор")
    println("Какой ингредиент Вы хотели найти?")
    val ingredient: String = readln()
    var flag = false
    for (i in recipe) {
        if (ingredient in recipe) {
            println("Ингредиент $ingredient в рецепте есть")
            flag = true
            break
        }

    }
    if (!flag)
        println("Такого ингредиента в рецепте нет")
}

fun main() {
    receiptBook()
}