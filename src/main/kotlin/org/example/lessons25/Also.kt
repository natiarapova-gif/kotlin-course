package org.example.lessons25

//Задание 3: Использование also для логирования
//Создайте функцию, принимающую объект Person и выводящую информацию об объекте в консоль в красивом, отформатированном виде. Используй with для создания контекста Person и возможности использовать поля объекта напрямую без обращения к переменной.
//Создайте объект Person и используйте also для добавления почты и печати данных в консоль с помощью метода который только что создали.

fun printPersonInfo(person: Person) {
    with(person) {
        println("""
            Person:
              name = $name
              age = $age
              email = $email
        """.trimIndent())
    }
}

val person = Person("Bob", 25).also {
    it.email = "bob@example.com"
    printPersonInfo(it)
}