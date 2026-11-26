//B
fun timesThree(x: Int): Int {   //參數變數相當於使用val來建立的區域變數，所以無法將它設成其他值
    val y = x * 3
    return y
}

//C
fun maxValue(args: Array<Int>): Int {
    var max = args[0]
    var x = 1
    while (x < args.size) {
        var item = args[x]
        max = if (max >= item) max else item
        x = x + 1
    }
    return max
}