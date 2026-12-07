package org.example.lessons25

//Задание 5: Использование run для преобразования и инициализации Employee
//Перепиши предыдущую задачу на использование run вместо with.

fun personToEmployeeRun(person: Person, position: String): Employee =
    person.run {
        Employee(name, age, position).apply { email = person.email }
    }