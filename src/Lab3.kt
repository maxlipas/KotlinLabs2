//var 15
//11.1 baza
open class Div(val x: Int, val y: Int) {

    fun getInfo(): String {
        return "x = $x, y = $y"
    }

    fun process(): Int {
        return x / y
    }
}
//
//fun main() {
//    print("Введите x: ")
//    val x = readLine()!!.toInt()
//
//    print("Введите y: ")
//    val y = readLine()!!.toInt()
//
//    val obj = Div(x, y)
//
//    println(obj.getInfo())
//    println("Целая часть от деления: ${obj.process()}")
//}
//
//11.2 baza
//class DivChild(x: Int, y: Int, val z: Double) : Div(x, y) {
//    fun processNew(): Double {
//        return x / z + y / z
//    }
//
//    fun getInfoNew(): String {
//        return "x = $x, y = $y, z = $z"
//    }
//}
//fun main() {
//    print("Введите x: ")
//    val x = readLine()!!.toInt()
//    print("Введите y: ")
//    val y = readLine()!!.toInt()
//    print("Введите z: ")
//    val z = readLine()!!.toDouble()
//
//    val parent = Div(x, y)
//    val child = DivChild(x, y, z)
//
//    println("Родитель: ${parent.getInfo()}")
//    println("Потомок: ${child.getInfoNew()}")
//    println("Результат потомка: ${child.processNew()}")
//}

//11.3 baza/
open class Car(val brand: String, val power: Double, val seats: Int) {

    open fun getQ(): Double {
        return 0.1 * power * seats
    }

    fun getInfo(): String {
        return "Марка: $brand, Мощность: $power кВт, Число мест: $seats"
    }
}

class CarChild(brand: String, power: Double, seats: Int, val year: Int) : Car(brand, power, seats) {

    override fun getQ(): Double {
        val t = 2026
        return super.getQ() - 1.5 * (t - year)
    }

    fun getInfoChild(): String {
        return "Марка: $brand, Мощность: $power кВт, Число мест: $seats, Год изготовления: $year"
    }
}

fun main() {
    print("Введите марку: ")
    val brand = readLine()!!
    print("Введите мощность (КВт): ")
    val power = readLine()!!.toDouble()
    print("Введите число мест: ")
    val seats = readLine()!!.toInt()
    print("Введите год изготовления: ")
    val year = readLine()!!.toInt()

    val parent = Car(brand, power, seats)
    val child = CarChild(brand, power, seats, year)

    println("1 уровнь")
    println(parent.getInfo())
    println("Качество Q: ${parent.getQ()}")

    println("2 уровнь")
    println(child.getInfoChild())
    println("Качество Qp: ${child.getQ()}")
}