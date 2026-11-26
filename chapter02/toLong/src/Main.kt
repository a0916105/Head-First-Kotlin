//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
fun main() {
    //TIP 当文本光标位于高亮显示的文本处时按 <shortcut actionId="ShowIntentionActions"/>
    // 查看 IntelliJ IDEA 建议如何修正。

    /* 將數值轉換成其他型態 */
    var x = 5   //Int
    var z: Long = x.toLong()    //toLong()會建立一個新的Long物件，物件的值與Int物件一樣
    println("z = $z")

    //小心外溢
    var a = 42L
    var b: Int = a.toInt()
    println("b = $b")

    var c = 1234567890123
    var d: Int = c.toInt()  //外溢造成數值變成1912276171
    println("d = $d")

    var e = 123.456
    var f: Int = e.toInt()  //去除小數點後面部份
    println("f = $f")
}