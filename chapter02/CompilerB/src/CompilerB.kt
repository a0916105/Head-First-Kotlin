fun main(args: Array<String>) {

    val firemen = arrayOf("Pugh", "Pugh", "Barney McGrew", "Cuthbert", "Dibble", "Grub")
    var firemenNo = 0

    //幫firemen陣列裡面的每一個消防員印出一行文字
    while (firemenNo < 6) {
        println("Firemen number $firemenNo is ${firemen[firemenNo]}")
        firemenNo = firemenNo + 1
    }
}