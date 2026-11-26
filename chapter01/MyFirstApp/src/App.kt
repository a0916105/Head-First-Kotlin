fun main(args: Array<String>) {
    println("Pow!")

    //這是註解
    //做某件事(陳述式)
    var x = 3   //變數
    val name = "Cormoran"   //常數
    x = x * 10
    print("x is $x.")

    //不斷做某件事(迴圈)
    while (x > 20) {
        x = x - 1
        print(" x is now $x.")
    }
    for (i in 1..10) {
        x = x + 1
        print(" x is now $x.")
    }

    //在符合某個條件時，做某件事(分支)
    if (x == 20) {
        println(" x must be 20.")
    } else {
        println(" x isn't 20.")
    }
    if (name.equals("Cormoran")) {
        println("$name Strike")
    }

    //布林測試的範例程式
    var y = 4   //將y設為4
    while (y > 3) {
        //因為y大於3，迴圈程式會執行
        println(y)
        y = y - 1
    }
    var z = 27
    while (z == 10) {
        //因為z是27，迴圈程式不會執行
        println(z)
        z = z + 6
    }

    //迴圈範例
    var a = 1
    println("Before the loop. a = $a.")
    while (a < 4) {
        println("In the loop. a = $a.")
        a = a +1
    }
    println("After the loop. a = $a.")

    //條件分支
    val b = 3
    val c = 1
    if (b > c)
        println("b is greater than c")
    else
        println("b is not greater than c")

    println("This line runs no matter what")

    //用if來回傳一個值
    println(if (b > c) "b is greater than c" else "b is not greater than c")    //else不能拿掉，否則會無法編譯，因為false時，還是需要給程式字串或指示
}