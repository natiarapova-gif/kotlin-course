package org.example.lessons25

//Задание 6: Использование let для безопасного преобразования Person в Employee
//Создайте функцию toEmployee, которая расширяет класс Person, который может быть null. В функции используйте функцию let для создания Employee, только если объект Person не null. В противном случае возвращается null

fun Person?.toEmployee(position: String): Employee? =
    this?.let { p ->
        Employee(p.name, p.age, position).apply { email = p.email }
    }