package org.example.lessons27

//Задание 1
//Создай Enum со статусами прохождения теста (passed, broken, failed).
//Создай Enum с типами жилой недвижимости для сайта аренды, включая человекопонятные названия этих типов.
//Создай Enum с планетами солнечной системы, включая расстояние до солнца в астрономических единицах и вес планеты.

enum class TestStatus { PASSED, BROKEN, FAILED }

enum class PropertyType(val displayName: String) {
    APARTMENT("Квартира"),
    HOUSE("Дом"),
    ROOM("Комната"),
    STUDIO("Студия"),
    TOWNHOUSE("Таунхаус"),
    COTTAGE("Коттедж"),
    DUPLEX("Дуплекс")
}

enum class Planet(val distanceAu: Double, val massKg: Double) {
    MERCURY(0.39, 3.30e23),
    VENUS(0.72, 4.87e24),
    EARTH(1.00, 5.97e24),
    MARS(1.52, 6.42e23),
    JUPITER(5.20, 1.90e27),
    SATURN(9.58, 5.68e26),
    URANUS(19.22, 8.68e25),
    NEPTUNE(30.05, 1.02e26)
}

//Задание 2
//Создай функцию, которая выводит на печать человекочитаемые названия типов недвижимости в порядке возрастания длины названия enum.

fun printPropertyTypesByEnumNameLength() {
    PropertyType.entries
        .sortedBy { it.name.length }     // сортировка по длине имени константы
        .forEach { println(it.displayName) }
}

//Задание 3
//Создай функцию, которая принимает лямбду без аргументов и возвращаемого значения и возвращает Enum со статусом прохождения теста в зависимости от того как выполнится принятая лямбда:
//если без исключений - PASSED
//если будет AssertionError - FAILED
//прочие исключения  - BROKEN

fun runTest(block: () -> Unit): TestStatus =
    try {
        block()
        TestStatus.PASSED
    } catch (e: AssertionError) {
        TestStatus.FAILED
    } catch (e: Throwable) {
        TestStatus.BROKEN
    }

fun main() {
    println(runTest { /* ничего не делаем */ })                  // PASSED
    println(runTest { throw AssertionError("boom") })           // FAILED
    println(runTest { throw IllegalStateException("oops") })    // BROKEN
    println(runTest { check(false) })                           // BROKEN (check → IllegalStateException)
}

//Задание 4
//Создай функцию, которая принимает лямбду и возвращает enum планеты.
//Лямбда должна принимать планету и возвращать булево значение.
//Лямбда здесь выступает в качестве фильтра, который должен отфильтровать список всех планет по какому-либо признаку (расстояние или вес). Вернуть нужно первый элемент из отфильтрованного списка или выкинуть исключение если список пустой.

enum class Planet(val distanceAu: Double, val massKg: Double) {
    MERCURY(0.39, 3.30e23),
    VENUS(0.72, 4.87e24),
    EARTH(1.00, 5.97e24),
    MARS(1.52, 6.42e23),
    JUPITER(5.20, 1.90e27),
    SATURN(9.58, 5.68e26),
    URANUS(19.22, 8.68e25),
    NEPTUNE(30.05, 1.02e26)
}

fun findPlanet(predicate: (Planet) -> Boolean): Planet =
    Planet.entries.firstOrNull(predicate)
        ?: throw NoSuchElementException("Нет планеты, удовлетворяющей условию фильтра")

fun main() {
    // Первая планета дальше 10 а.е. -> URANUS
    println(findPlanet { it.distanceAu > 10.0 })

    // Первая планета тяжелее 1e27 кг -> JUPITER
    println(findPlanet { it.massKg > 1e27 })

    // Первая планета ближе 0.1 а.е. -> исключение
    try {
        println(findPlanet { it.distanceAu < 0.1 })
    } catch (e: NoSuchElementException) {
        println("Исключение: ${e.message}")
    }
}

//Вывод:
//URANUS
//JUPITER
//Исключение: Нет планеты, удовлетворяющей условию фильтра
