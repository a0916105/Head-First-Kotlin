fun main(args: Array<String>) {
    //建立一個剪刀(Scissors)石頭(Rock)布(Paper)陣列
    val options = arrayOf("Rock", "Paper", "Scissors")
    //取得電腦的選擇
    val gameChoice = getGameChoice(options)
    //更改options底下物件
    /*updateArray(options)
    println(options[2])*/
    //取得使用者的選擇
    val userChoice = getUserChoice(options)
    //顯示結果
    printResult(userChoice, gameChoice)
}

//取得電腦選擇的函式
fun getGameChoice(optionsParam: Array<String>) =    //如果函式的內容只有一個運算式，可用=將{}和return陳述式移除，甚至編譯器能從運算式判斷回傳型態的話，可以省略宣告回傳型態
    optionsParam[(Math.random() * optionsParam.size).toInt()]

//更改options底下物件的函式
/*fun updateArray(optionsParam: Array<String>) {
    optionsParam[2] = "Fred"
}*/

//取得使用者選擇的函式
fun getUserChoice(optionsParam: Array<String>): String {    //有回傳值就必須在()後宣告；不回傳的話，可以省略或宣告Unit
    var isValidChoice = false   //用來指出是否輸入有效
    var userChoice = ""
    //Loop until the user enters a valid choice
    while (!isValidChoice) {
        //Ask the user for their choice
        print("Please enter one of the following:")
        for (item in optionsParam) print(" $item")  //將optionsParam陣列內的值分批指派給item並執行迴圈的內文
        println(".")
        //Read the user input
        val userInput = readLine()  //readLine()會在讀到檔案的結尾時回傳null
        //Validate the user input
        if (userInput != null && userInput in optionsParam) {   //確認輸入不是null，而且是options陣列的選項
            isValidChoice = true
            userChoice = userInput
        }
        //If the choice is invalid, inform the user
        if (!isValidChoice) println("You must enter a valid choice.")
    }
    return userChoice
}

//顯示結果的函式
fun printResult(userChoice: String, gameChoice: String) {   //參數變數相當於使用val來建立的區域變數，所以無法將它設成其他值
    val result: String
    //Figure out the result
    if (userChoice == gameChoice) result = "Tie!"
    else if ((userChoice == "Rock" && gameChoice == "Scissors") ||
        (userChoice == "Paper" && gameChoice == "Rock") ||
        (userChoice == "Scissors" && gameChoice == "Paper")) result = "You win!"
    else result = "You lose!"
    //Print the result
    println("You chose $userChoice. I chose $gameChoice. $result")
}