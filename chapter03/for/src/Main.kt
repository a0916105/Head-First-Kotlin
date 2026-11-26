//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
fun main() {
    for (x in 1..10) println(x)

    for (x in 1 until 10) println(x)    //until不含結束數字

    for (x in 11 downTo 1) println(x)

    for (x in 1..10 step 2) println(x)  //step間隔大小

    val optionsParam = arrayOf("Rock", "Paper", "Scissors")
    for (item in optionsParam) {    //也可用於陣列
        println("$item is an item in the array")
    }
    for (index in optionsParam.indices) {    //用indices遍歷陣列的索引
        println("Index $index has item ${optionsParam[index]}")
    }
    for ((index, item) in optionsParam.withIndex()) {   //用withIndex遍歷陣列的索引和內容物件
        println("Index $index has item $item")
    }
}