package org.example.lessons27

//Дополнительное задание 2
//Заготовки для задачи
//
//enum class CoffeeType(val cost: Double, val coffeeBase: String, val recommendedSugar: Int, val hasMilk: Boolean = false) {
//    ESPRESSO(2.50, "Espresso", 0),
//    LATTE(3.00, "Latte", 2, true),
//    CAPPUCCINO(2.75, "Cappuccino", 1, true),
//    AMERICANO(2.25, "Americano", 0);
//    fun description() = "The $coffeeBase ${if (hasMilk) "with" else "without"} milk costs \$$cost and is best with $recommendedSugar spoons of sugar."
//}
//
//enum class CharacterTypes {
//    CTO,
//    UX_UI,
//    CRM, // Customer Relationship Manager
//    GAME_DEV,
//    TEAM_LEAD,
//    BACKEND_DEV,
//    PM,
//    SYSADMIN,
//    QA
//}
//Напиши функцию, которая определит, какой тип кофе предложить посетителю исходя из его функциональной принадлежности.
//
//Эспрессо - СТО или тимлид
//Латте - дизайнеры и геймдев
//Капучино - Менеджеры
//Американо - бэкендеры и сисадмины
//Для QA добавь в enum ещё один вид напитка: Nescafe classic
//
//Реши задачу через доработку enum CharacterTypes

enum class CoffeeType(
    val cost: Double,
    val coffeeBase: String,
    val recommendedSugar: Int,
    val hasMilk: Boolean = false
) {
    ESPRESSO(2.50, "Espresso", 0),
    LATTE(3.00, "Latte", 2, true),
    CAPPUCCINO(2.75, "Cappuccino", 1, true),
    AMERICANO(2.25, "Americano", 0),
    NESCAFE_CLASSIC(1.50, "Nescafe Classic", 0);

    fun description() =
        "The $coffeeBase ${if (hasMilk) "with" else "without"} milk costs \$$cost and is best with $recommendedSugar spoons of sugar."
}

enum class CharacterTypes(val coffeeType: CoffeeType) {
    CTO(CoffeeType.ESPRESSO),
    UX_UI(CoffeeType.LATTE),
    CRM(CoffeeType.CAPPUCCINO),        // Customer Relationship Manager -> менеджер
    GAME_DEV(CoffeeType.LATTE),
    TEAM_LEAD(CoffeeType.ESPRESSO),
    BACKEND_DEV(CoffeeType.AMERICANO),
    PM(CoffeeType.CAPPUCCINO),         // Project Manager -> менеджер
    SYSADMIN(CoffeeType.AMERICANO),
    QA(CoffeeType.NESCAFE_CLASSIC)
}

fun suggestCoffee(character: CharacterTypes): CoffeeType = character.coffeeType

fun main() {
    CharacterTypes.entries.forEach { role ->
        val coffee = suggestCoffee(role)
        println("${role.name.padEnd(12)} -> ${coffee.coffeeBase}")
    }
}

//Вывод:
//text
//CTO          -> Espresso
//UX_UI        -> Latte
//CRM          -> Cappuccino
//GAME_DEV     -> Latte
//TEAM_LEAD    -> Espresso
//BACKEND_DEV  -> Americano
//PM           -> Cappuccino
//SYSADMIN     -> Americano
//QA           -> Nescafe Classic