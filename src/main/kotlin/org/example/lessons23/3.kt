package org.example.lessons23

// 3. Дубликаты в списке

fun List<Int>.duplicates(): Set<Int> {
    val seen = mutableSetOf<Int>()
    val result = mutableSetOf<Int>()
    for (number in this) {
        if (!seen.add(number)) {
            result.add(number)
        }
    }
    return result
}

// Анонимная функция-расширение
val duplicatesAnon = fun List<Int>.(): Set<Int> {
    val seen = mutableSetOf<Int>()
    val result = mutableSetOf<Int>()
    for (number in this) {
        if (!seen.add(number)) {
            result.add(number)
        }
    }
    return result
}

// Лямбда с указанием типа
val duplicatesTyped: List<Int>.() -> Set<Int> = {
    val seen = mutableSetOf<Int>()
    val result = mutableSetOf<Int>()
    for (number in this) {
        if (!seen.add(number)) {
            result.add(number)
        }
    }
    result
}
