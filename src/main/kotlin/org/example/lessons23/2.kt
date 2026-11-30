package org.example.lessons23

// 2. Сумма цифр числа

fun sumDigits(number: Long): Int {
    require(number > 0) { "Число должно быть больше нуля" }
    return number.toString().sumOf { it.digitToInt() }
}

// Анонимная функция
val sumDigitsAnon = fun(number: Long): Int {
    require(number > 0) { "Число должно быть больше нуля" }
    return number.toString().sumOf { it.digitToInt() }
}

// Лямбда с указанием типа
val sumDigitsTyped: (Long) -> Int = { number ->
    require(number > 0) { "Число должно быть больше нуля" }
    number.toString().sumOf { it.digitToInt() }
}

// Лямбда без указания типа переменной
val sumDigitsLambda = { number: Long ->
    require(number > 0) { "Число должно быть больше нуля" }
    number.toString().sumOf { it.digitToInt() }
}
