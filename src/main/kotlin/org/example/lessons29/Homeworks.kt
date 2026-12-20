package org.example.lessons29

// Задание 1
//Создай дата класс сотрудника компании Employee, содержащий:
//имя
//статус трудоустройства (булево)
//дата рождения (строка)
//должность CharacterTypes
//список подчинённых с типом Employee

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import java.io.File

enum class CharacterTypes {
    CTO,
    UX_UI,
    CRM,          // Customer Relationship Manager
    FRONTEND_DEV,
    TEAM_LEAD,
    BACKEND_DEV,
    PM,
    SYSADMIN,
    QA
}

data class Employee(
    val name: String,
    val isEmployed: Boolean,
    val birthDate: String,
    val position: CharacterTypes,
    val subordinates: List<Employee> = emptyList()
)

// Задание 2
//Создай объекты рабочей группы так, чтобы у CTO был PM и CRM, у PM было два тим-лида (на фронт и бэк) и у каждого было по группе сотрудников подходящего для его стека профиля.

fun buildTeam(): Employee {
    // --- Фронтовое направление ---
    val uxDesigner  = Employee("Алиса Иванова",   true, "1992-03-15", CharacterTypes.UX_UI)
    val frontendDev = Employee("Борис Петров",    true, "1994-07-22", CharacterTypes.FRONTEND_DEV)
    val frontendLead = Employee(
        "Карина Смирнова", true, "1988-11-05", CharacterTypes.TEAM_LEAD,
        subordinates = listOf(uxDesigner, frontendDev)
    )

    // --- Бэкенд-направление ---
    val backendDev = Employee("Денис Кузнецов",  true, "1991-01-30", CharacterTypes.BACKEND_DEV)
    val sysadmin   = Employee("Елена Морозова",  true, "1989-09-12", CharacterTypes.SYSADMIN)
    val qa         = Employee("Фёдор Волков",    true, "1993-05-18", CharacterTypes.QA)
    val backendLead = Employee(
        "Галина Лебедева", true, "1987-04-25", CharacterTypes.TEAM_LEAD,
        subordinates = listOf(backendDev, sysadmin, qa)
    )

    // --- Менеджеры ---
    val pm  = Employee(
        "Генрих Орлов", true, "1986-08-08", CharacterTypes.PM,
        subordinates = listOf(frontendLead, backendLead)
    )
    val crm = Employee("Ирина Соколова", true, "1990-02-14", CharacterTypes.CRM)

    // --- CTO ---
    return Employee(
        "Джек Романов", true, "1982-12-01", CharacterTypes.CTO,
        subordinates = listOf(pm, crm)
    )
}

//Структура:
CTO
├── PM
│   ├── TEAM_LEAD (frontend)
│   │   ├── UX_UI
│   │   └── FRONTEND_DEV
│   └── TEAM_LEAD (backend)
│       ├── BACKEND_DEV
│       ├── SYSADMIN
│       └── QA
└── CRM

// Задание 3
//Создай функцию в которой:
//сериализуй CTO в текст с настройкой prettyPrinting
//текст запиши в файл в корне проекта.

fun saveCtoToFile(cto: Employee, path: String = "employee.json") {
    val gson = GsonBuilder()
        .setPrettyPrinting()
        .create()
    File(path).writeText(gson.toJson(cto))
}
//Вывод:
val cto = buildTeam()
saveCtoToFile(cto)

//Результат в employee.json:
//json
{
    "name": "Джек Романов",
    "isEmployed": true,
    "birthDate": "1982-12-01",
    "position": "CTO",
    "subordinates": [
    {
        "name": "Генрих Орлов",
        "isEmployed": true,
        "birthDate": "1986-08-08",
        "position": "PM",
        "subordinates": [
        {
            "name": "Карина Смирнова",
            "isEmployed": true,
            "birthDate": "1988-11-05",
            "position": "TEAM_LEAD",
            "subordinates": [
            { "name": "Алиса Иванова", "isEmployed": true, "birthDate": "1992-03-15", "position": "UX_UI", "subordinates": [] },
            { "name": "Борис Петров", "isEmployed": true, "birthDate": "1994-07-22", "position": "FRONTEND_DEV", "subordinates": [] }
            ]
        },
        {
            "name": "Галина Лебедева",
            "isEmployed": true,
            "birthDate": "1987-04-25",
            "position": "TEAM_LEAD",
            "subordinates": [
            { "name": "Денис Кузнецов", "isEmployed": true, "birthDate": "1991-01-30", "position": "BACKEND_DEV", "subordinates": [] },
            { "name": "Елена Морозова", "isEmployed": true, "birthDate": "1989-09-12", "position": "SYSADMIN", "subordinates": [] },
            { "name": "Фёдор Волков", "isEmployed": true, "birthDate": "1993-05-18", "position": "QA", "subordinates": [] }
            ]
        }
        ]
    },
    {
        "name": "Ирина Соколова",
        "isEmployed": true,
        "birthDate": "1990-02-14",
        "position": "CRM",
        "subordinates": []
    }
    ]
}

// Задание 4
//Создай функцию в которой:
//прочитай текст из файла
//десериализуй его в объект класса Employee
//распечатай в консоль

fun loadEmployeeFromFile(path: String = "employee.json"): Employee {
    val gson = Gson()
    val json = File(path).readText()
    return gson.fromJson(json, Employee::class.java)
}

fun main() {
    val cto = loadEmployeeFromFile()
    println(cto)
}

// Вывод:
Employee(name=Джек Романов, isEmployed=true, birthDate=1982-12-01, position=CTO, subordinates=[Employee(name=Генрих Орлов, ...), Employee(name=Ирина Соколова, ...)])

// Задание 5
//Для любителей алгоритмов. Не обязательное для выполнения.
//Прочитай текст из файла и десериализуй в объект класса Employee.
//Сгруппируй всех сотрудников по их должности.
//Выведи в консоль в виде секций: должность и имена сотрудников через запятую.
//Получение всех сотрудников выполняется через рекурсивную функцию, которая принимает объект Employee а возвращает список всех Employee без вложений.

// Рекурсивно собираем всех сотрудников в плоский список
fun flatten(employee: Employee): List<Employee> =
    listOf(employee) + employee.subordinates.flatMap { flatten(it) }

fun printEmployeesByPosition(root: Employee) {
    val gson = Gson()
    val json = File("employee.json").readText()
    val cto = gson.fromJson(json, Employee::class.java)

    flatten(cto)
        .groupBy { it.position }
        .toSortedMap()                       // стабильный порядок секций
        .forEach { (position, employees) ->
            println("$position: ${employees.joinToString(", ") { it.name }}")
        }
}

// Вывод:
//BACKEND_DEV: Денис Кузнецов
//CRM: Ирина Соколова
//CTO: Джек Романов
//FRONTEND_DEV: Борис Петров
//PM: Генрих Орлов
//QA: Фёдор Волков
//SYSADMIN: Елена Морозова
//TEAM_LEAD: Карина Смирнова, Галина Лебедева
//UX_UI: Алиса Иванова

