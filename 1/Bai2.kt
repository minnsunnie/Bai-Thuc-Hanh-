fun main(){
//Xác định một danh sách chỉ có thể đọc
    println("Xác định một danh sách chỉ có thể đọc")
    val numbers = listOf(1, 2, 3, 4, 5, 6)

//Lấy kích thước của danh sách
    println("Lấy kích thước của danh sách")
    println(numbers.size)

    //Lấy mục đầu tiên trong danh sách
    println("Lấy mục đầu tiên trong danh sách")
    println(numbers[0])

    //Lấy bản sao của danh sách theo thứ tự đảo ngược
    val list=listOf("red", "blue", "green").reversed()
    println("Lấy bản sao của danh sách theo thứ tự đảo ngược")
    println(list)

    //Xác định một danh sách các chuỗi có thể thay đổi
    val entrees = mutableListOf<String>()
    println("Xác định một danh sách các chuỗi có thể thay đổi")
    println(entrees)

    //Thêm một mục vào danh sách có thể thay đổi
    entrees.add("spaghetti")
    println("Thêm một mục vào danh sách có thể thay đổi")
    println(entrees)

    //Sửa đổi một mục trong danh sách có thể thay đổi
    println("Sửa đổi một mục trong danh sách có thể thay đổi")
    entrees[0] = "lasagna"
    println(entrees)

    //Xóa một mục khỏi danh sách có thể thay đổi
    println("Xóa một mục khỏi danh sách có thể thay đổi")
    entrees.removeAt(0)

    //Sử dụng vòng lặp for để lặp lại các mục trong một danh sách
    println("Sử dụng vòng lặp for để lặp lại các mục trong một danh sách")
    for (element in entrees) {
        // Perform an operation with each item
        println(element)
    }

    //Sử dụng vòng lặp while để lặp lại các mục trong một danh sách
    var index = 0
    println("Sử dụng vòng lặp while để lặp lại các mục trong một danh sách")
    while (index < entrees.size) {
        println(entrees[index])
        index++
    }

    //Số ký tự trong một Chuỗi
    val name = "Android"
    println("Số ký tự trong một Chuỗi: Android")
    println(name.length)

    //Sử dụng một biến trong mẫu Chuỗi
    val number = 10
    println("Sử dụng một biến trong mẫu Chuỗi: people")
    println("$number people")

    //Sử dụng một biểu thức trong mẫu Chuỗi
    val numberss = 10
    val groups = 5
    println("Sử dụng một biểu thức trong mẫu Chuỗi: people")
    println("${numberss * groups} people")

}
//lop truu tuong
abstract class Dwelling() {
}

//Lớp trừu tượng có một thuộc tính trừu tượng
abstract class Dwellings() {
    abstract val buildingMaterial: String
}

//Lớp trừu tượng có một phương thức trừu tượng
abstract class Dwellingss() {
    abstract fun floorArea(): Double
}

//Đánh dấu một lớp là open để lớp đó có thể phân lớp con
open class RoundHut(residents: Int) {
}

//Tạo lớp con bằng cách mở rộng lớp mẹ
class SquareCabin : Dwelling()



