data class Pizza(val name: String, val pricePerSlice: Double, val quantity: Int)

fun main() {
    val ints = listOf(1, 2, 3, 4, 5)

    val pizza = listOf(Pizza("Sunny Chicken", 4.5, 4),
        Pizza("Goat and Nut", 4.0, 1),
        Pizza("Tropical", 3.0, 2),
        Pizza("The Garden", 3.5, 3))

    val minInt = ints.minBy({ it })
    val minInt2 = ints.minBy({ int: Int -> int })
    val sumInts = ints.sum()
    val sumInts2 = ints.sumBy { it }
    val sumInts3 = ints.sumByDouble({ it.toDouble() })
    val sumInts4 = ints.sumByDouble { int: Int -> int.toDouble() }

    //val lowPrice = pizza.min()    //min()無法處理List<Pizza>
    val lowPrice2 = pizza.minBy({ it.pricePerSlice })
    val highQuantity = pizza.maxBy { p: Pizza -> p.quantity }
    val highQuantity3 = pizza.maxBy { it.quantity }
    val totalPrice = pizza.sumByDouble { it.pricePerSlice * it.quantity }
}