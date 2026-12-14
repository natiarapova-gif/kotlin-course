package org.example.lessons26

//Задача 1
//Создайте текстовый файл workspace/task1/example.txt. Запишите в него строку "Hello, Kotlin!", а затем проверьте, существует ли файл. Реши задачу с использованием scope функции без создания переменной.

import java.io.File

fun main() {
    File("workspace/task1/example.txt").apply {
        parentFile.mkdirs()               // создаём родительские папки, если их нет
        writeText("Hello, Kotlin!")
        if (exists()) println("Файл существует: ${absolutePath}")
        else println("Файл не найден")
    }
}

//Задача 2
//Создайте директорию workspace/task2/testDir. Проверьте, является ли она директорией, и выведите её абсолютный путь.

import java.io.File

fun main() {
    File("workspace/task2/testDir").apply {
        mkdirs()
        if (isDirectory) println("Это директория: ${absolutePath}")
        else println("Не удалось создать директорию")
    }
}

//Задача 3
//Создайте директорию workspace/task3/structure. Внутри директории structure создайте папку myDir с двумя вложенными поддиректориями subDir1 и subDir2. Проверьте, что myDir действительно содержит эти поддиректории. Используй scope функции для минимизации создания переменных а так же метод file.resolve("myDir") для создания нового объекта File путём добавления к существующему пути ещё одной секции. И так же для других директорий.

import java.io.File

fun main() {
    File("workspace/task3/structure").apply {
        mkdirs()
        resolve("myDir").apply {
            mkdirs()
            resolve("subDir1").mkdirs()
            resolve("subDir2").mkdirs()

            val names = listFiles()?.map { it.name } ?: emptyList()
            println("myDir содержит subDir1: ${"subDir1" in names}")
            println("myDir содержит subDir2: ${"subDir2" in names}")
        }
    }
}

//Задача 4
//Создайте директорию workspace/task4/temp. Внутри директории temp создайте несколько вложенных файлов и директорий. Удалите директорию workspace/task4 со всем содержимым

import java.io.File

fun main() {
    File("workspace/task4/temp").apply {
        resolve("nested/dir").mkdirs()
        resolve("nested/dir/file.txt").apply { writeText("data") }
        resolve("file2.txt").writeText("more data")
        resolve("emptyDir").mkdirs()
    }

    if (File("workspace/task4").deleteRecursively())
        println("workspace/task4 удалена со всем содержимым")
    else
        println("Не удалось удалить")
}

//Задача 5
//Создайте файл workspace/task5/config/config.txt. запишите в него список параметров (в формате ключ=значение), а затем прочитайте файл и выведите только значения.

import java.io.File

fun main() {
    File("workspace/task5/config/config.txt").apply {
        parentFile.mkdirs()
        writeText(
            """
            host=localhost
            port=8080
            user=admin
            password=secret
            """.trimIndent()
        )
    }

    File("workspace/task5/config/config.txt")
        .readLines()
        .filter { it.contains("=") }
        .forEach { println(it.substringAfter("=").trim()) }
}
//Вывод:
//localhost
//8080
//admin
//secret

//Задача 6
//Пройди по всем вложенным директориям workspace и выведи в консоль сначала пути директорий, а потом пути файлов

import java.io.File

fun main() {
    val root = File("workspace")

    println("=== Директории ===")
    root.walk()
        .filter { it.isDirectory && it != root }   // исключаем сам workspace
        .forEach { println(it.path) }

    println("=== Файлы ===")
    root.walk()
        .filter { it.isFile }
        .forEach { println(it.path) }
}

//Задача 7
//Создайте директорию workspace/task7/docs. Проверь, есть ли файл с именем readme.md. Если файла нет, создайте его и запишите текст "This is a README file.". Проверьте текст в файле.

import java.io.File

fun main() {
    File("workspace/task7/docs").apply {
        mkdirs()
        resolve("readme.md").apply {
            if (!exists()) {
                writeText("This is a README file.")
                println("Файл создан")
            } else {
                println("Файл уже существует")
            }
            println("Текст в файле: ${readText()}")
        }
    }
}

//Задача 8
//Создайте файлы
//workspace/task8/data/1/4/prod/data14.mysql
//workspace/task8/data/2/3/prod/data23.mysql
//workspace/task8/data/5/2/prod/data52.mysql
//Создайте директорию workspace/task8/backup и скопируйте туда файлы из workspace/task8/data сохраняя структуру директорий. Для копирования используй метод copyTo. Для получения относительного пути начиная от data используй relativeTo от пути до файла, передавая в него путь до базовой директории (то-есть data). Полученный relative фрагмент можно присоединить к пути бэкапа через resolve и таким образом получить путь назначения копирования, например workspace/task8/backup/1/4/prod/data14.mysql сохраняя весь относительный путь.

import java.io.File

fun main() {
    val dataDir = File("workspace/task8/data")
    val backupDir = File("workspace/task8/backup").apply { mkdirs() }

    // 1. Создаём исходные файлы
    listOf(
        "1/4/prod/data14.mysql",
        "2/3/prod/data23.mysql",
        "5/2/prod/data52.mysql"
    ).forEach { rel ->
        dataDir.resolve(rel).apply {
            parentFile.mkdirs()
            writeText("content of $rel")
        }
    }

    // 2. Копируем с сохранением относительных путей
    dataDir.walk()
        .filter { it.isFile }
        .forEach { file ->
            val relative = file.relativeTo(dataDir)          // 1/4/prod/data14.mysql
            val destination = backupDir.resolve(relative.path)
            destination.parentFile.mkdirs()
            file.copyTo(destination, overwrite = true)
            println("Скопирован: $relative")
        }
}