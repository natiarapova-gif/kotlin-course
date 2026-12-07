package org.example.lessons25


//Задание 2: Использование apply для инициализации объекта Employee
//Создайте объект Employee и используйте apply для инициализации его полей email и department.

val employee = Employee("Alice", 30, "Developer").apply {
    email = "alice@example.com"
    department = "IT"
}