//lambda程式碼：{ 參數(可使用多參數) -> lambda內文 }
//{ x: Int -> x + 5 }沒有名稱，所以是匿名
fun addFive(x: Int) = x + 5

//lambda沒有參數可以省略->
//{ lambda內文 }

//將lambda指派給變數(val或var)
var addFive = { x: Int -> x + 5 }
val addInts = { x: Int, y: Int -> x + y }

//lambda運算式是有型態的，也稱為函式型態：它代表的是lambda的參數與回傳值的型態
//(parameters) -> return_type
val msg = { x: Int -> "The value is $x" }   //(Int) -> String
//也可以先給lambda指定型態，再給完整程式碼
val add: (Int, Int) -> Int = { x: Int, y: Int -> x + y }
val greeting: () -> String = { "Hello!" }   //沒有參數直接用()

//編譯器可以判斷lambda參數型態
val addSix: (Int) -> Int = { x -> x+6 } //val addSix: (Int) -> Int = { x: Int -> x+6 }

//型態別名：使用typealias來幫既有的形態指定不同的名稱
typealias DoubleConversion = (Double) -> Double

//將lambda傳給函式
/*
fun 函式名稱(
    參數: 參數型態,
    lambda名稱: (參數型態) -> lambda回傳型態
): 回傳型態 {

}
*/
fun convert(
    x: Double,
    //converter: (Double) -> Double
    converter: DoubleConversion
): Double {
    val result = converter(x)
    println("$x is converted to $result")
    return result
}
//只有一個參數且那個參數是lambda，可以簡化
fun convertFive(
    converter: (Int) -> Double
): Double {
    val result = converter(5)
    println("5 is converted to $result")
    return result
}

//函式可以回傳lambda
fun getConversionLambda(str: String): DoubleConversion {
    if (str == "CentigradeToFahrenheit") {
        return { it * 1.8 + 32 }
    } else if (str == "KgsToPounds") {
        return { it * 2.204623 }
    } else if (str == "PoundsToUSTons") {
        return { it / 2000.0 }
    } else {
        return { it }
    }
}

//接收與回傳lambda的函式(公斤轉磅, 磅轉頓)->公斤轉頓
fun combine(
    lambda1: DoubleConversion,
    lambda2: DoubleConversion
): DoubleConversion {
    return { x: Double -> lambda2(lambda1(x)) }
}

fun main(args: Array<String>) {
    //將lambda指派給變數var，也能使用新的lambda更改變數
    addFive = { y: Int -> 5 + y }
    println("Pass 6 to addFive: ${addFive(6)}")
    //將lambda指派給變數時，就是將一段程式指派給它，而不是程式的執行結果，必須明確地呼叫lambda才能執行
    val result = addInts(6, 7)  //addInts.invoke(6, 7)
    println("Pass 6, 7 to addInts: $result")

    //先給lambda指定型態，再給完整程式碼
    val intLambda: (Int, Int) -> Int = { x, y -> x * y }
    println("Pass 10, 11 to intLambda: ${intLambda(10, 11)}")

    //單一參數換可以成it
    val addSeven: (Int) -> Int = { it + 7 } //val add7: (Int) -> Int = { x -> x + 7 }
    println("Pass 12 to addSeven: ${addSeven(12)}")

    //使用Unit來指出lambda沒有回傳值或不能讀取
    val myLambda: () -> Unit = { println("Hi") }
    myLambda()
    val calculation: (Int, Int) -> Unit = { x, y -> x + y }

    //沒指定型態的變數 = { lambda內文 }，變數不是lambda的型態，但當lambda執行時，會回傳lambda內文
    val x = { "Pow!" }
    println(x)
    println(x())

    //呼叫有傳給lambda的函式
    //函式名稱(傳入參數, { 參數: 參數型態 -> lambda內文 })
    //另一種寫法：函式名稱(傳入參數) { 參數: 參數型態 -> lambda內文 }
    convert(20.0) { it * 1.8 + 32 } //convert(20.0, { c: Double -> c * 1.8 +32 })
    //只有一個參數且那個參數是lambda，可以完全移除()
    convertFive { it * 1.8 +32 }    //convertFive() { it * 1.8 +32 }

    //Convert 2.5kg to Pounds
    println("Convert 2.5kg to Pounds: ${getConversionLambda("KgsToPounds")(2.5)}")

    //Define two conversion lambdas
    val kgsToPoundsLambda = getConversionLambda("KgsToPounds")
    val poundsToUSTonsLambda = getConversionLambda("PoundsToUSTons")

    //Combine the two lambdas to create a new one
    val kgsToUSTonsLambda = combine(kgsToPoundsLambda, poundsToUSTonsLambda)

    //Use the new lambda to convert 17.4 to US tons
    val value = 17.4
    println("$value kgs is ${convert(value, kgsToUSTonsLambda)} US tons")
}