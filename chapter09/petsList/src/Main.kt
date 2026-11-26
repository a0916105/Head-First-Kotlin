fun main() {
    val petsLiam = listOf("Cat","Dog", "Fish", "Fish")
    val petsSophia = listOf("Cat","Owl")
    val petsNoah = listOf("Dog", "Dove", "Dog", "Dove")
    val petsEmily = listOf("Hedgehog")

    val pets: MutableList<String> = mutableListOf()
    pets.addAll(petsLiam)
    pets.addAll(petsSophia)
    pets.addAll(petsNoah)
    pets.addAll(petsEmily)

    println("寵物總數：${pets.size}")

    val petsSet = pets.toSet()
    println("寵物種類：${petsSet.size}")

    val petsList = petsSet.toMutableList()
    petsList.sort()
    println(petsList)
}