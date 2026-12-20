package org.example.lessons29

fun main() {
    // Задание 2 + 3
    val cto = buildTeam()
    saveCtoToFile(cto)

    // Задание 4
    val loaded = loadEmployeeFromFile()
    println("Загружен CTO: ${loaded.name}, подчинённых: ${loaded.subordinates.size}")

    // Задание 5
    println("\n=== Сотрудники по должностям ===")
    printEmployeesByPosition(loaded)
}