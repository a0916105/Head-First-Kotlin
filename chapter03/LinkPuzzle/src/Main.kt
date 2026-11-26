//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
fun main() {
    var x = 0
    var y = 20
    for (outer in 1..3) {
        for (inner in 4 downTo 2) {
            //1)
            //x += 6

            //2)
            //x--

            //3)
            //y = x + y

            //4)
            //y = 7

            //5)
            /*x = x + y
            y = x - 7*/

            //6)
            x = y
            y++

            y++
            x += 3
        }
        y -= 2
    }
    println("$x $y")
}