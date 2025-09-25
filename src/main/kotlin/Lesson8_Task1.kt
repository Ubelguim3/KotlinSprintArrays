fun viewsCalculator() {
    val views = intArrayOf(11212, 8322, 4212, 1022, 2444, 1234, 933)
    var totalViews = 0
    for (i in views) {
        totalViews += i
    }
    println("Всего данная реклама собрала $totalViews просмотров")
}

fun main() {
    viewsCalculator()
}