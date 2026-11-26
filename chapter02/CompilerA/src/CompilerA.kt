fun main(args: Array<String>) {

    val hobbits = arrayOf("Frodo", "Sam", "Merry", "Pippin")
    var x = 0

    //幫hobbits陣列裡面的每一個名稱印出一行文字
    while (x < 4) {
        println("${hobbits[x]} is a good Hobbit name")
        x = x + 1
    }
}