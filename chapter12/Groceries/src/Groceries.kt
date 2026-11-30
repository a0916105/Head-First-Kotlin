data class Grocery(
    val name: String, val category: String,
    val unit: String, val unitPrice: Double,
    val quantity: Int
)

fun main(args: Array<String>) {
    val groceries = listOf(
        Grocery("Tomatoes", "Vegetable", "lb", 3.0, 3),
        Grocery("Mushrooms", "Vegetable", "lb", 4.0, 1),
        Grocery("Bagels", "Bakery", "Pack", 1.5, 2),
        Grocery("Olive oil", "Pantry", "Bottle", 6.0, 1),
        Grocery("Ice cream", "Frozen", "Pack", 3.0, 2)
    )

    //min和max可用於自然順序
    val ints = listOf(1, 2, 3, 4)
    val maxInt = ints.max()

    //minBy與maxBy可傳遞規則，回傳型態與集合項目的形態一致。如果對著沒有任何項目的集合呼叫，會回傳null
    val highestUnitPrice = groceries.maxBy { it.unitPrice * 5 }
    println("highestUnitPrice: $highestUnitPrice")
    val lowestQuantity = groceries.minBy { it.quantity }
    println("lowestQuantity: $lowestQuantity")

    //sumBy用於Int；sumByDouble用於Double
    val sumQuantity = groceries.sumBy { it.quantity }
    println("sumQuantity: $sumQuantity")
    val totalPrice = groceries.sumByDouble { it.quantity * it.unitPrice }
    println("totalPrice: $totalPrice")

    //filter可以使用lambda提供的規則(true)來搜尋或過濾一個集合，最後回傳一個List(如果用來處理Map，會回傳一個Map)
    val vegetables = groceries.filter { it.category == "Vegetable" }
    println("vegetables: $vegetables")
    //回傳不是(false)的項目
    val notFrozen = groceries.filterNot { it.category == "Frozen" }
    println("notFrozen: $notFrozen")

    //用map(這裡是方法名，不是集合的Map)對集合執行轉換，回傳的是List
    val groceryNames = groceries.map { it.name }
    println("groceryNames: $groceryNames")
    val halfUnitPrice = groceries.map { it.unitPrice * 0.5 }
    println("halfUnitPrice: $halfUnitPrice")

    //filter與map搭配
    val newPices = groceries.filter { it.unitPrice > 3.0 }
        .map { it.unitPrice * 2 }
    println("newPices: $newPices")

    //forEach的運作方式就像for迴圈
    println("Grocery names： ")
    groceries.forEach { println(it.name) }

    println("Grocery with unitPrice >3.0： ")
    //filter與forEach搭配
    /*
    for (item in groceries) {
        if (item.unitPrice > 3.0) println(item.name)
    }
    */
    groceries.filter { it.unitPrice > 3.0 }
        .forEach { println(it.name) }

    //lambda可以讀取變數
    /*
    var itemNames = ""
    for (item in groceries) {
        itemNames += "${item.name} "
    }
    println("itemNames: $itemNames")
    */
    var itemNames = ""
    groceries.forEach({ itemNames += "${it.name} " })
    println("itemNames: $itemNames")

    //使用groupBy將集合分組
    groceries.groupBy { it.category }.forEach {
        println(it.key)
        it.value.forEach { println("    ${it.name}") }
    }

    //fold(初始值) { 初始值與累加值, 項目 -> lambda內文 }
    val ints3 = listOf(1, 2, 3)
    val sumOfInts = ints3.fold(0) { runningSum, item -> runningSum + item }
    println("sumOfInts: $sumOfInts")

    val productOfInts = ints3.fold(1) { runningProduct, item -> runningProduct * item }
    println("productOfInts: $productOfInts")

    val names = groceries.fold("") { string, item -> string + " ${item.name}" }
    println("names: $names")

    val changeFrom50 = groceries.fold(50.0) { change, item
        -> change - item.unitPrice * item.quantity }
    println("changeFrom50: $changeFrom50")
}