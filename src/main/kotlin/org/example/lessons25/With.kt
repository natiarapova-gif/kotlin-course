package org.example.lessons25

//Задание 4: Использование with для преобразование Person в Employee
//Создайте объект класса Person. Используйте функцию with, чтобы создать из этого объекта Employee, указав дополнительно должность. Возвращаемым значением должен быть новый объект Employee.

fun personToEmployeeWith(person: Person, position: String): Employee =
    with(person) {
        Employee(name, age, position).apply { email = person.email }
    }