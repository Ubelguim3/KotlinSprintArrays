fun changeRecipe() {
    val recipe = arrayOf("Лук", "Укроп", "Петрушка", "Картофель", "Мясо")
    println("Какой ингредиенты Вы бы хотели заменить?")
    val removeIngredient = readln()
    if (removeIngredient in recipe) {
        val indexOfIngredient = recipe.indexOf(removeIngredient)
        println("Какой ингредиент Вы бы хотели добавить")
        val addIngredient = readln()
        recipe.set(indexOfIngredient, addIngredient)
        println("Готово, вот обновленный список ингредиентов: ")
        for (i in recipe)
            println(i)
    } else {
        println("Данного ингредиента нет в списке.")
    }
}


fun main() {
    changeRecipe()
}