fun main(){
    //Tạo một nhóm từ danh sách
    val numbers = listOf(0, 3, 8, 4, 0, 5, 5, 8, 9, 2)
    val setOfNumbers = numbers.toSet()
    println("Tạo một nhóm từ danh sách")
    println(numbers)

    //Xác định một nhóm
    val set1 = setOf(1,2,3)
    val set2 = mutableSetOf(3, 4, 5)
    println("Xác định nhóm set1= $set1")
    println("Xác định nhóm set2= $set2")

    //Phép toán trên nhóm
    set1.intersect(set2) // 3
    println("set1 giao voi set2 la:${set1.intersect(set2)}")
    set1.union(set2) // 1, 2, 3, 4, 5
    println("set1 hop voi set2 la:${set1.union(set2)}")

    //Tạo một sơ đồ có thể thay đổi
    val peopleAges = mutableMapOf<String, Int>(
        "Fred" to 30,
        "Ann" to 23
    )
    println("Tạo một sơ đồ có thể thay đổi")
    println(peopleAges)

    //Đặt một giá trị trong sơ đồ có thể thay đổi
    peopleAges.put("Barbara", 42)
    peopleAges["Joe"] = 51
    println("Đặt một giá trị trong sơ đồ có thể thay đổi: barbara(42),joe(51)")
    println(peopleAges)

    //Lặp lại tập hợp
    println("Lặp lại tập hợp")
    peopleAges.forEach { print("${it.key} is ${it.value}, ") }

    //Chuyển đổi từng mục trong một tập hợp
    println("Chuyển đổi từng mục trong một tập hợp")
    println(peopleAges.map { "${it.key} is ${it.value}" }.joinToString(", ") )

    //Lọc các mục trong một tập hợp
    val filteredNames = peopleAges.filter { it.key.length < 4 }
    println("Lọc các mục có 3 ký tự trở xuống trong một tập hợp")
    println(filteredNames)

    //Các phép toán khác trên tập hợp
    val words = listOf("about", "acute", "balloon", "best", "brief", "class")
    val filteredWords = words.filter { it.startsWith("b", ignoreCase = true) }
        .shuffled()
        .take(2)
        .sorted()
    println(filteredWords.shuffled())
    println(filteredWords.take(2))
    println(filteredWords.sorted())

}
