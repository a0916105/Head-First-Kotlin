fun main(args: Array<String>) {
    //List類似陣列，但無法更改它儲存的參考。當順序很重要時適用，可以讓多個元素參考同一個物件
    val shopping = listOf("Tea", "Eggs", "Milk")    //shopping: List<String>
    if (shopping.size > 0) {    //確定List的大小大於0，避免使用get()時收到無效的索引，丟出ArrayIndexOutOfBoundsException
        println(shopping.get(0))    //使用get()取得索引為0的項目
    }
    //遍歷List裡面的所有項目
    for (item in shopping) println(item)
    //確認List裡面有沒有特定物件的參考
    if (shopping.contains("Milk")) {
        println(shopping.indexOf("Milk"))   //並取得它的索引
    }

    //希望List的值是可以更改的，就要使用MutableList
    var mShoppingList = mutableListOf("Tea", "Eggs", "Milk")    //mShoppingList: MutableList<String>
    println("mShoppingList original: $mShoppingList")
    //使用add加入新值
    //mShoppingList.add("Milk")
    mShoppingList.add(1, "Milk")    //也可指定要插入的索引
    println("mShoppingList add: $mShoppingList")
    //使用removeAt或remove移除值
    /*if (mShoppingList.size > 1) {
        mShoppingList.removeAt(1)
    }*/
    if (mShoppingList.contains("Milk")) {
        mShoppingList.remove("Milk")
    }
    println("mShoppingList remove: $mShoppingList")
    //使用addAll加入另一個集合
    val extraShopping = listOf("Cookies", "Sugar", "Eggs")
    mShoppingList.addAll(extraShopping)
    println("mShoppingList items added: $mShoppingList")
    //使用set將某索引的值換成另一個
    if (mShoppingList.contains("Tea")) {
        mShoppingList.set(mShoppingList.indexOf("Tea"), "Coffee")
    }
    //使用sort來自然排序
    mShoppingList.sort()
    println("mShoppingList sorted: $mShoppingList")
    //使用reverse來反向排序
    mShoppingList.reverse()
    println("mShoppingList reversed: $mShoppingList")
    //用於後面Set的備份用
    val shoppingBackup = mShoppingList.toMutableList()
    //使用shuffle來隨機排序
    mShoppingList.shuffle()
    println("mShoppingList shuffled: $mShoppingList")
    //使用removeAll移除另一個集合指定的項目
    val toRemove = listOf("Milk", "Sugar")
    mShoppingList.removeAll(toRemove)
    println("mShoppingList removeAll: $mShoppingList")
    //使用retainAll保留另一個集合指定的項目，但移除其他的項目
    val toRetain = listOf("Cookies", "Eggs")
    mShoppingList.retainAll(toRetain)
    println("mShoppingList retainAll: $mShoppingList")
    //使用toList來製作List或MutableList的List副本，如果是用toMutableList()會建立MutableList的副本
    val shoppingCopy = mShoppingList.toList()   //使用sorted、reversed、shuffled也是回傳List的副本
    println("shoppingCopy: $shoppingCopy")
    //使用clear來移除所有項目
    mShoppingList.clear()
    println("mShoppingList clear: $mShoppingList")

    //Set不允許重複，而且不在乎它保存的值的順序(無序)。當獨特性很重要時適用，絕不能用多個元素參考同一個物件(內部使用===來測試)或視為相等的物件(內部使用==來測試)，所以如果要使用自訂類別，需考慮是否要覆寫hashCode與equals的規則
    val friendSet = setOf("Jim", "Sue", "Nick") //如果有重複的值會被忽略，也就是只會保存一個
    //使用contains來檢查有沒有特定的值
    val isFredGoing = friendSet.contains("Fred")
    //遍歷Set裡面的所有項目
    for (item in friendSet) println(item)

    //希望Set的值是可以更改的，就要使用MutableSet
    val mFriendSet = mutableSetOf("Jim", "Sue")
    println("mFriendSet: $mFriendSet")
    //使用add加入新值
    mFriendSet.add("Nick")
    println("mFriendSet add: $mFriendSet")
    //使用remove移除值，還有MutableSet也有removeAll與retainAll可以用
    mFriendSet.remove("Nick")
    println("mFriendSet remove: $mFriendSet")
    //使用clear來移除所有項目
    mFriendSet.clear()
    println("mFriendSet clear: $mFriendSet")
    //可以使用toSet或toList來製作Set或MutableSet的副本，也可以用toSet將List或MutableList複製到Set裡面，甚至陣列(可用toTypedArray()將集合複製到新陣列)、Set、List都可以互轉
    //Set和List可以互轉便於使用某個集合比較有效率的操作，例如：要檢查List有沒有重複的值，可將List複製到Set，再檢查各個集合的size
    if (mShoppingList.size > mShoppingList.toSet().size) {
        println("mShopping有重複的值")
    }
    //==可以用來比較兩個Set或兩個List，如果一個是Set，一個是MutableSet，可以直接比較，不需先轉換
    //載入shoppingBackup
    mShoppingList = shoppingBackup
    //如果是用toMutableSet()會建立MutableSet的副本，同樣也有toMutableList()函式可以用於複製到新的MutableList
    val mShoppingSet = mShoppingList.toMutableSet()
    println("mShoppingSet: $mShoppingSet")
    //使用addAll加入另一個集合
    val moreShopping = setOf("Chives", "Spinach", "Milk")
    mShoppingSet.addAll(moreShopping)
    println("mShoppingSet items added: $mShoppingSet")
    //用toMutableList()函式可以用於複製到MutableList
    mShoppingList = mShoppingSet.toMutableList()
    println("mShoppingList new version: $mShoppingList")

    //Map使用 鍵/值。可以兩個以上的鍵參考同一物件(值可以重複)，但不能使用重複的鍵。
    //建立 鍵是String，值是Recipe資料物件的Map
    val r1 = Recipe("Chicken Soup")
    val r2 = Recipe("Quinoa Salad")
    val r3 = Recipe("Thai Curry")
    val r4 = Recipe("Jambalaya")
    val r5 = Recipe("Sausage Rolls")
    val recipeMap = mapOf("Recipe1" to r1, "Recipe2" to r2, "Recipe3" to r3)    //recipeMap: Map<String, Recipe>
    //使用containsKey檢查有沒有特定的鍵
    recipeMap.containsKey("Recipe1")
    //使用containsValue檢查有沒有特定的值
    val recipeToCheck = Recipe("Chicken Soup")
    if (recipeMap.containsValue(recipeToCheck)) {
        println("recipeMap含有Chicken Soup")
    }
    //使用get與getValue取得特定鍵的值，當特定鍵不存在時，get會回傳null，而getValue會丟出例外
    if (recipeMap.containsKey("Recipe1")) {
        val recipe = recipeMap.getValue("Recipe1")
        println("key：value = Recipe1：$recipe")
    }
    //遍歷Map裡面的所有項目
    for ((key, value) in recipeMap) {
        println("Key is $key, value is $value")
    }

    //希望Map的值是可以更改的，就要使用MutableMap
    val mRecipeMap = mutableMapOf("Recipe1" to r1, "Recipe2" to r2, "Recipe3" to r3)    //mRecipeMap: MutableMap<String, Recipe>
    println("mRecipeMap original: $mRecipeMap")
    //使用put將項目放入，如果已有特定鍵，會替換那個鍵的值，並回傳原始值
    mRecipeMap.put("Recipe4", r4)   //新版可用mRecipeMap["Recipe4"] = r4
    println("mRecipeMap put: $mRecipeMap")
    //使用remove(key)移除項目
    mRecipeMap.remove("Recipe4")
    println("mRecipeMap remove: $mRecipeMap")
    //使用remove(key, value)移除項目，只會移除同時符合鍵與值的項目
    val recipeToRemove = Recipe("不符合，所以沒移除")
    mRecipeMap.remove("Recipe2", recipeToRemove)
    println("mRecipeMap remove2: $mRecipeMap")
    //使用putAll一次將許多鍵/值放入
    val recipesToAdd = mapOf("Recipe4" to r4, "Recipe5" to r5)
    mRecipeMap.putAll(recipesToAdd)
    println("mRecipeMap updated: $mRecipeMap")
    //使用containsKey檢查有沒有特定的鍵，並使用getValue取得特定鍵的值
    if (mRecipeMap.containsKey("Recipe1")) {
        println("Recipe1 is: ${mRecipeMap.getValue("Recipe1")}")
    }
    //和其他集合一樣也可以建立副本：toMap()建立唯讀副本
    val recipeMapCopy = mRecipeMap.toMap()
    println("recipeMapCopy: $recipeMapCopy")
    //Map或MutableMap可以用toList()將所有的鍵/值複製到新的List物件
    val RecipeList = mRecipeMap.toList()
    println("RecipeList: $RecipeList")
    //MutableMap也有toMutableMap()與toMutableList()函式
    //使用entries取得將所有的鍵/值(key=value)複製到新的Set物件
    val recipeEntries = mRecipeMap.entries
    println("recipeEntries: $recipeEntries")
    //使用keys回傳以Set或MutableSet形式的鍵；使用values回傳以Collection或MutableCollection形式的值
    //注意：entries、keys與values屬性是Map或MutableMap的實際內容。它們不是副本。如果使用MutableMap，這些屬性是可以更改的。
    //檢查Map有沒有重複的值
    if (mRecipeMap.size > mRecipeMap.values.toSet().size) { //使用toSet()將Map的值複製到Set，移除重複值
        println("mRecipeMap contains duplicates values")
    }
    //使用clear來移除所有項目
    mRecipeMap.clear()
    println("mRecipeMap clear: $mRecipeMap")
}

data class Recipe(var name: String)