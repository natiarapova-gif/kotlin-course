package org.example.lessons28

import java.time.*
import java.time.format.DateTimeFormatter
import java.time.temporal.Temporal
import java.util.Locale

// 1. Создай текущую метку времени и выведи её на печать (чтобы ещё раз запомнить название этого класса)
val currentTimestamp: Instant = Instant.now()
// println(currentTimestamp) // запомнить: класс Instant

// 2. Создай дату своего дня рождения.
val birthday: LocalDate = LocalDate.of(1997, 12, 22)

// 3. Создай период между датой своего рождения и текущей датой. Выведи на печать количество лет из этого периода.
val periodSinceBirthday: Period = Period.between(birthday, LocalDate.now())

// 4. Создай функцию, которая принимает тип Temporal и выводит форматированное значение в зависимости от того, содержит ли аргумент время и часовой пояс. Temporal - это общий тип для разных классов даты-времени. В форматированном значении нужно выводить часы, минуты, секунды и таймзону, если они представлены в переданном объекте. Обработай в методе все типы дат, которые знаешь. Реализуй два варианта функции - с собственный форматированием и с форматами из ISO коллекции.
//1)
fun formatCustom(temporal: Temporal): String = when (temporal) {
    is LocalDate ->
        temporal.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"))

    is LocalTime ->
        temporal.format(DateTimeFormatter.ofPattern("HH:mm:ss"))

    is LocalDateTime ->
        temporal.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))

    is ZonedDateTime ->
        temporal.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss z"))

    is OffsetDateTime ->
        temporal.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss XXX"))

    is Instant ->
        temporal.atZone(ZoneOffset.UTC)
            .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss 'UTC'"))

    else -> temporal.toString()
}
//2)
fun formatIso(temporal: Temporal): String = when (temporal) {
    is LocalDate        -> temporal.format(DateTimeFormatter.ISO_LOCAL_DATE)
    is LocalTime        -> temporal.format(DateTimeFormatter.ISO_LOCAL_TIME)
    is LocalDateTime    -> temporal.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
    is ZonedDateTime    -> temporal.format(DateTimeFormatter.ISO_ZONED_DATE_TIME)
    is OffsetDateTime   -> temporal.format(DateTimeFormatter.ISO_OFFSET_DATE_TIME)
    is Instant          -> temporal.format(DateTimeFormatter.ISO_INSTANT)
    else                -> temporal.toString()
}

// 5. Создай объекты дат и / или времени которые мы изучили и по очереди передай их в метод созданный выше. Не используй в них метод now()
val localDate     = LocalDate.of(2024, 4, 1)
val localTime     = LocalTime.of(9, 30, 15)
val localDateTime = LocalDateTime.of(2024, 4, 1, 9, 30, 15)
val zonedDateTime = ZonedDateTime.of(2024, 4, 1, 9, 30, 15, 0, ZoneId.of("Europe/Madrid"))
val offsetDateTime = OffsetDateTime.of(2024, 4, 1, 9, 30, 15, 0, ZoneOffset.of("+03:00"))
val instant        = Instant.ofEpochSecond(1_712_000_000)

// 6. Создайте функцию identifyGeneration, которая расширяет класс LocalDate и печатает строку, определяющую, к какому поколению принадлежит человек родившийся в эту дату: "Бумер" для тех, кто родился с 1946 по 1964 год включительно, и "Зумер" для тех, кто родился с 1997 по 2012 год включительно. Если дата рождения не попадает ни в один из этих диапазонов, функция должна печатать "Не определено". Для сравнения дат используй методы isAfter(otherDate) и isBefore(otherDate) или проверку вхождения в диапазон. Объекты с эталонными датами вынеси в приватные поля файла с методом identifyGeneration.
private val boomerStart = LocalDate.of(1946, 1, 1)
private val boomerEnd   = LocalDate.of(1964, 12, 31)
private val zoomerStart = LocalDate.of(1997, 1, 1)
private val zoomerEnd   = LocalDate.of(2012, 12, 31)

fun LocalDate.identifyGeneration() {
    val generation = when {
        !isBefore(boomerStart) && !isAfter(boomerEnd) -> "Бумер"
        !isBefore(zoomerStart) && !isAfter(zoomerEnd) -> "Зумер"
        else -> "Не определено"
    }
    println(generation)
}
fun main() {
    // 1
    println("Текущая метка времени (Instant): $currentTimestamp")

    // 2 + 3
    println("Дата рождения: $birthday")
    println("Полных лет: ${periodSinceBirthday.years}")

    // 4 + 5
    println("\n=== Кастомное форматирование ===")
    listOf(localDate, localTime, localDateTime, zonedDateTime, offsetDateTime, instant)
        .forEach { println(formatCustom(it)) }

    println("\n=== ISO-форматирование ===")
    listOf(localDate, localTime, localDateTime, zonedDateTime, offsetDateTime, instant)
        .forEach { println(formatIso(it)) }
    // 6
    println("\n=== Поколения ===")
    LocalDate.of(1960, 5, 10).identifyGeneration()   // Бумер
    LocalDate.of(2005, 3, 20).identifyGeneration()   // Зумер
    LocalDate.of(1985, 7, 1).identifyGeneration()    // Не определено

    // 7
    println("\n=== Ловушка с високосным годом ===")
    val formatter = DateTimeFormatter.ofPattern("MMMM dd", Locale.forLanguageTag("ru"))

    val firstDate  = LocalDate.of(2023, 2, 25).plusDays(10)
    val secondDate = LocalDate.of(2024, 2, 25).plusDays(10)

    println(firstDate.format(formatter))    // Март 07
    println(secondDate.format(formatter))   // Март 06
}
// 7. Создай два объекта даты: 25 февраля 2023 года и 25 февраля 2024 года. Создай форматтер, который форматирует дату в месяц и день.
// 8. Выведи первую отформатированную дату, прибавив к ней 10 дней.
// 9. Выведи вторую отформатированную дату, прибавив к ней 10 дней. Найди отличия)))
fun main() {
    val formatter = DateTimeFormatter.ofPattern("MMMM dd", Locale.forLanguageTag("ru"))

    val date2023 = LocalDate.of(2023, 2, 25)
    val date2024 = LocalDate.of(2024, 2, 25)

    println(date2023.plusDays(10).format(formatter))   // Март 07
    println(date2024.plusDays(10).format(formatter))   // Март 06
}
//Вывод:
//Март 07
//Март 06
//Разница в один день возникает потому, что 2024 год — високосный: в феврале 29 дней вместо 28. Метод plusDays(10) работает по реальному календарю, а не по абстрактному «30-дневному» месяцу, поэтому «перескок» через границу февраля даёт разное число марта.
//Это классическая иллюстрация того, почему нельзя считать даты простым сложением секунд/дней без учёта календарной структуры — именно для этого в java.time есть LocalDate.plusDays, Period, ChronoUnit и т.д.