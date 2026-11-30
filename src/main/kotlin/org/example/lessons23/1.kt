package org.example.lessons23

import kotlin.math.abs

// 1. Среднее арифметическое чётных чисел

fun averageEven(numbers: List<Int>): Double {
    require(numbers.isNotEmpty()) { "Список не должен быть пустым" }
    val evens = numbers.filter { it % 2 == 0 }
    require(evens.isNotEmpty()) { "В списке нет чётных чисел" }
    return evens.average()
}

// Анонимная функция
val averageEvenAnon = fun(numbers: List<Int>): Double {
    require(numbers.isNotEmpty()) { "Список не должен быть пустым" }
    val evens = numbers.filter { it % 2 == 0 }
    require(evens.isNotEmpty()) { "В списке нет чётных чисел" }
    return evens.average()
}

// Лямбда с указанием типа
val averageEvenTyped: (List<Int>) -> Double = { numbers ->
    require(numbers.isNotEmpty()) { "Список не должен быть пустым" }
    val evens = numbers.filter { it % 2 == 0 }
    require(evens.isNotEmpty()) { "В списке нет чётных чисел" }
    evens.average()
}

// Лямбда без указания типа переменной
val averageEvenLambda = { numbers: List<Int> ->
    require(numbers.isNotEmpty()) { "Список не должен быть пустым" }
    val evens = numbers.filter { it % 2 == 0 }
    require(evens.isNotEmpty()) { "В списке нет чётных чисел" }
    evens.average()
}