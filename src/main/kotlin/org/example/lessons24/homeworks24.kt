package org.example.lessons24

//Задачи на синтаксис функций высшего порядка.
// 1. Создай функцию, которая:
// 1.1 принимает булево значение
// 1.2 принимает функцию, принимающую строку и ничего не возвращающую
// 1.3 возвращает целое число
// 2. Создай функцию расширения целого числа, которая:
// 2.1 принимает функцию расширения целого числа, принимающую строку и возвращающую список строк
// 2.2 возвращает список строк
// 3. Создай функцию с двумя дженериками расширяющую первый дженерик, которая:
// 3.1 принимает функцию расширяющую первый дженерик, ничего не принимает и возвращает второй дженерик
// 3.2 возвращает второй дженерик
// 4. Создай функцию, которая:
// 4.1 принимает строку
// 4.2 возвращает функцию, которая ничего не принимает и возвращает строку
// 5. Создай функцию расширяющую дженерик, которая:
// 5.1 ничего не принимает
// 5.2.возвращает функцию, принимающую строку и возвращающую дженерик

//Задание 6.
//Скопируй набор кодов цвета и функцию окрашивания строки в переданный в неё цвет из набора.
//Напиши функцию colorizeWords которая печатает слова из длинного предложения разбитого по пробелу разным цветом. Правило подбора цвета для каждого слова нужно передавать в виде функции, которая принимает слово и возвращает это же слово но уже "в цвете" через функцию colorize.
//Функция colorizeWords должна расширять строку и эту же строку и обрабатывать.

// Напиши несколько функций обработки слов:
//- цвет слова зависит от его характеристик (для каждой характеристики отдельный цвет):
//- начинается с большой буквы
//- длина меньше трёх символов
//- длина больше 6 символов
//- длина кратна двум
//- для всех прочих отдельный цвет.
//- цвет слова выбирается по очереди из списка цветов для каждого слова через счётчик. Когда счётчик доходит до края списка слов - он обнуляется и начинается заново.
//- цвет слова выбирается по очереди из списка цветов для каждого слова через счётчик. Счётчиком управляет функция, находящаяся в изменяемой переменной. Сначала это функция с инкрементом счётчика. Когда счётчик доходит до края списка цветов, нужно заменить функцию счётчика на функцию с декрементом. Когда счётчик доходит до нуля - заменить функцию счётчика на функцию с инкрементом и так далее.
//Создай переменную с длинным текстом (например из этого урока) и вызови у этой переменной функцию colorizeWords и передай в неё по очереди каждую из функций, проверь результат в консоли.



// 1. Принимает Boolean и функцию (String) -> Unit, возвращает Int
fun task1(flag: Boolean, action: (String) -> Unit): Int {
    action("flag = $flag")
    return if (flag) 1 else 0
}

// 2. Расширение Int.
// Принимает функцию-расширение Int: Int.(String) -> List<String>
// Возвращает List<String>
fun Int.task2(block: Int.(String) -> List<String>): List<String> {
    return this.block("some string")
}

// 3. Расширение первого дженерика T.
// Принимает функцию T.() -> R, возвращает R
fun <T, R> T.task3(block: T.() -> R): R {
    return block()
}

// 4. Принимает String, возвращает функцию () -> String
fun task4(value: String): () -> String {
    return { value }
}

// 5. Расширение дженерика T.
// Ничего не принимает, возвращает функцию (String) -> T
fun <T> T.task5(): (String) -> T {
    return { this }
}


// 6. Задание

object Colors {
    const val RESET = "\u001B[0m"
    const val RED = "\u001B[31m"
    const val GREEN = "\u001B[32m"
    const val YELLOW = "\u001B[33m"
    const val BLUE = "\u001B[34m"
    const val PURPLE = "\u001B[35m"
    const val CYAN = "\u001B[36m"
    const val WHITE = "\u001B[37m"
}

fun String.colorize(color: String): String {
    return "$color$this${Colors.RESET}"
}

// Расширение String: печатает слова, окрашивая их по переданному правилу
fun String.colorizeWords(colorRule: (String) -> String) {
    this.split(" ")
        .filter { it.isNotBlank() }
        .forEach { word ->
            println(colorRule(word))
        }
}

private val defaultPalette = listOf(
    Colors.RED,
    Colors.GREEN,
    Colors.YELLOW,
    Colors.BLUE,
    Colors.PURPLE,
    Colors.CYAN,
    Colors.WHITE
)

// Правило 1: цвет зависит от характеристик слова
fun colorByFeatures(word: String): String {
    return when {
        word.firstOrNull()?.isUpperCase() == true -> word.colorize(Colors.RED)
        word.length < 3 -> word.colorize(Colors.GREEN)
        word.length > 6 -> word.colorize(Colors.YELLOW)
        word.length % 2 == 0 -> word.colorize(Colors.BLUE)
        else -> word.colorize(Colors.WHITE)
    }
}

// Правило 2: цвета идут по кругу через счётчик
fun makeCyclicColorRule(
    palette: List<String> = defaultPalette
): (String) -> String {
    var index = 0
    return { word ->
        val color = palette[index]
        index = (index + 1) % palette.size
        word.colorize(color)
    }
}

// Правило 3: «маятник» — счётчик идёт вперёд, затем назад, затем снова вперёд.
// Управление счётчиком находится в изменяемой переменной-функции.
fun makeBouncingColorRule(
    palette: List<String> = defaultPalette
): (String) -> String {
    if (palette.size == 1) {
        return { word -> word.colorize(palette[0]) }
    }

    var counter = 0
    var counterAction: () -> Unit = { counter++ }

    return { word ->
        val color = palette[counter]

        counterAction()

        when {
            counter >= palette.lastIndex -> counterAction = { counter-- }
            counter <= 0 -> counterAction = { counter++ }
        }

        word.colorize(color)
    }
}

fun main() {
    val text = "Функции высшего порядка это функции которые могут принимать другие функции в качестве аргументов или возвращать их в качестве результата"

    println("--- По характеристикам слова ---")
    text.colorizeWords(::colorByFeatures)

    println("--- Цвета по кругу ---")
    text.colorizeWords(makeCyclicColorRule())

    println("--- Цвета маятником ---")
    text.colorizeWords(makeBouncingColorRule())
}