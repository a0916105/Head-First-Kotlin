fun main(args: Array<String>){
    val wordArray1 = arrayOf("24/7", "multi-tier", "B-to-B", "dynamic", "pervasive")
    val wordArray2 = arrayOf("empowered", "leveraged", "aligned", "targeted")
    val wordArray3 = arrayOf("process", "paradigm", "solution", "portal", "vision")

    val arraySize1 = wordArray1.size
    val arraySize2 = wordArray2.size
    val arraySize3 = wordArray3.size

    val rand1 = (Math.random() * arraySize1).toInt()    //Math.random()回傳一個介於0和(最多)1之間的亂數
    val rand2 = (Math.random() * arraySize2).toInt()
    val rand3 = (Math.random() * arraySize3).toInt()

    //在變數名稱前面加上$即可在String裡面使用；要引用物件的屬性或呼叫它的函式，還有更複雜的運算式，可把它放在{}裡
    val phrase = "${wordArray1[rand1]} ${wordArray2[rand2]} ${wordArray3[rand3]}"
    println(phrase)

    var x = 42
    var value = "Value of x is $x"
    println(value)

    var myArray = arrayOf(1, 2, 3)
    var arraySize = "myArray has ${myArray.size} items"
    println(arraySize)
    var firstItem = "The first item is ${myArray[0]}"
    println(firstItem)

    var result = "myArray is ${if (myArray.size > 10) "large" else "small"}"
    println(result)

    //明確定義陣列的形態：Array<Type>
    var myByteArray: Array<Byte> = arrayOf(1, 2, 3)
    println(myByteArray)

    //var可以指向不同的陣列
    var myVarArray = arrayOf(1, 2, 3)
    myVarArray = arrayOf(4, 5)
    println(myVarArray.contentToString())

    //val永遠指向同一個陣列，但仍然可以修改陣列裡面的變數
    val myValArray = arrayOf(1, 2, 3)
    //myValArray = arrayOf(4, 5, 6)   //無法編譯
    println(myValArray.contentToString())
    myValArray[2] = 6
    println(myValArray.contentToString())
}