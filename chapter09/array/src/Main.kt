//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
fun main() {
    //使用arrayOf()建立陣列
    var array = arrayOf(1, 2, 3)

    //將陣列內容初始值設為null
    var nullArray: Array<String?> = arrayOfNulls(2) //arrayOf(null, null)

    //取得陣列大小
    val size = array.size
    println("array.size = $size")

    //將陣列反向排列
    array.reverse()
    println(array.contentToString())

    //確認它是否含某值
    val isIn = array.contains(1)
    println("isIn = $isIn")

    //計算項目總和(如果它們是數值)
    val sum = array.sum()
    println("sum = $sum")

    //計算項目平均值(如果它們是數值)
    val average = array.average()
    println("average = $average")

    //找出最小或最大值
    val min = array.min()
    println("min = $min")
    val max = array.max()
    println("max = $max")

    //按照自然順序排列(由小到大)
    array.sort()
    println(array.contentToString())
}