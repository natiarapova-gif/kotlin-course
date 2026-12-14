package org.example.lessons27

//Дополнительное задание 1 Светофор
//Заготовка для задачи:
//
//enum class Colors(val value: String) {
//    RED_COLOR("\u001B[31m"),
//    YELLOW_COLOR("\u001B[33m"),
//    GREEN_COLOR("\u001B[32m"),
//    RESET_COLOR("\u001B[0m")
//}
//
//const val LIGHT_SYMBOL = "\u25CF"
//
//// Функция для отображения сигнала
//fun showSignal(signal: TrafficLightSignal, altDuration: Long? = null) {
//    print("\r" + signal.color.value + LIGHT_SYMBOL + Colors.RESET_COLOR.value) // Выводим сигнал с возвратом каретки
//    Thread.sleep(altDuration ?: signal.duration)
//}
//
//fun clear() {
//    print("\r    ")
//    Thread.sleep(300)
//}
//Создай enum с перечислением для светофора. Enum должен включать цвет из класса Colors, длительность сигнала duration и количество миганий blinkTimes (может быть null). Мигание нужно установить только для зелёного сигнала.
//Реализовать функцию с бесконечным циклом, которая будет выводить сигналы светофора в порядке: красный (например 4 сек), жёлтый (например 2 сек), зелёный (например 3 сек), зелёный мигающий (например 4 раза).
//Отображение сигнала выполняется через showSignal(), после чего clear(), чтобы было видимое переключение.
//Мигание выполняется через попеременный вызов showSignal() с переопределением задержки в 300мс (второй аргумент) и clear().

import java.lang.Thread

enum class Colors(val value: String) {
    RED_COLOR("\u001B[31m"),
    YELLOW_COLOR("\u001B[33m"),
    GREEN_COLOR("\u001B[32m"),
    RESET_COLOR("\u001B[0m")
}

const val LIGHT_SYMBOL = "\u25CF"

// Enum сигналов светофора.
// blinkTimes == null означает, что сигнал не мигает (только GREEN имеет мигание).
enum class TrafficLightSignal(
    val color: Colors,
    val duration: Long,
    val blinkTimes: Int? = null
) {
    RED(Colors.RED_COLOR, 4000),
    YELLOW(Colors.YELLOW_COLOR, 2000),
    GREEN(Colors.GREEN_COLOR, 3000, blinkTimes = 4)
}

fun showSignal(signal: TrafficLightSignal, altDuration: Long? = null) {
    print("\r" + signal.color.value + LIGHT_SYMBOL + Colors.RESET_COLOR.value)
    Thread.sleep(altDuration ?: signal.duration)
}

fun clear() {
    print("\r    ")
    Thread.sleep(300)
}

fun runTrafficLight() {
    while (true) {
        for (signal in TrafficLightSignal.entries) {
            // 1. Показываем сигнал на его обычную длительность
            showSignal(signal)
            clear()

            // 2. Если у сигнала задано мигание — мигаем
            signal.blinkTimes?.let { times ->
                repeat(times) {
                    showSignal(signal, 300)   // переопределяем длительность на 300 мс
                    clear()
                }
            }
        }
    }
}

fun main() {
    runTrafficLight()
}

