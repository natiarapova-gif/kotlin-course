package org.example.lessons25

//Задание 1. Функция высшего порядка.
//Создайте функцию timeTracker, которая принимает другую функцию в качестве аргумента и измеряет время её выполнения. Функция timeTracker должна возвращать затраченное время в миллисекундах. Для измерения времени используйте System.currentTimeMillis() до и после выполнения переданной функции.

class Person(val name: String, val age: Int) {
    var email: String = ""
}

class Employee(val name: String, val age: Int, val position: String) {
    var email: String = ""
    var department: String = "General"
}

fun <T> timeTracker(block: () -> T): Long {
    val start = System.currentTimeMillis()
    block()
    return System.currentTimeMillis() - start
}

fun main() {
    val myFunction = {
        val list = List(10_000_000) { (0..10000).random() }
        list.sorted()
    }
    println("Time: ${timeTracker(myFunction)} ms")
}