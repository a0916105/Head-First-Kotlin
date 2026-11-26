//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
fun main() {
    val test = "Yes"
    //val test = "No"

    myFunction(test)
}

//不只一種解法，但仿照test，就只有一種
class BadException : Exception()

fun myFunction(test: String) {
    //print("t")
    //print("h")

    try {
        print("t")
        riskyCode(test)
        //print("r")
        print("o")
    } catch (e: BadException) {
        print("a")
    } finally {
        print("w")
        //print("s")
    }

    print("s")
}

fun riskyCode(test: String) {
    print("h")

    if (test == "Yes") {
        throw BadException()
    }

    print("r")
}