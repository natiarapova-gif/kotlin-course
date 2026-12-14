package org.example.lessons26

//Задача "Шифровальщик"
//Цель задания:
//Практика работы с файлами в Kotlin.
//Использование интерфейсов и реализация классов в Kotlin.
//Задача:
//Вам необходимо создать простую систему шифрования файлов. Система должна уметь находить файлы по указанному расширению, шифровать содержимое найденных файлов и записывать зашифрованные данные в новые файлы. Оригинальные файлы нужно переместить в директорию backup с сохранением их относительных путей.
//Шаги реализации:
//Определите два интерфейса:
//FileProcessor с методами:
//findFilesByExtension(extension: String, directory: File): List<File>
//encryptFiles(files: List<File>, encryptor: Encryptor)
//moveToBackup(files: List<File>, backupDir: File, base: File)
//Encryptor с методом:
//encrypt(content: String): String
//Реализуйте два класса:
//FileProcessorImpl, реализующий FileProcessor.
//EncryptorImpl, реализующий Encryptor.
//Создайте класс EncryptionManager, который:
//Принимает объекты FileProcessor и Encryptor в своём конструкторе.
//Имеет метод encryptFilesInDirectory(directory: File, backupDir: File, extension: String), который инициирует процесс поиска, шифрования и перемещения файлов.
//Условия выполнения:
//Используйте простой алгоритм шифрования, например, сдвиг символов на фиксированное число позиций в алфавите.
//При перемещении файлов в директорию backup сохраняйте относительные пути файлов относительно исходной директории.
//Для тестирования создайте несколько тестовых файлов разных типов и выполните шифрование.
//Тестирование:
//Проверьте работу системы шифрования на разных директориях и файлах.
//Убедитесь, что зашифрованные файлы корректно создаются, а оригинальные файлы переносятся в директорию backup.
//Протестируйте систему на различных типах файлов и разных уровнях вложенности директорий.

import java.io.File

interface Encryptor {
    fun encrypt(content: String): String
}

interface FileProcessor {
    fun findFilesByExtension(extension: String, directory: File): List<File>
    fun encryptFiles(files: List<File>, encryptor: Encryptor)
    fun moveToBackup(files: List<File>, backupDir: File, base: File)
}

class EncryptorImpl(private val shift: Int = 3) : Encryptor {
    override fun encrypt(content: String): String = buildString {
        for (c in content) {
            when {
                c in 'a'..'z' -> append('a' + (c - 'a' + shift).mod(26))
                c in 'A'..'Z' -> append('A' + (c - 'A' + shift).mod(26))
                c in 'а'..'я' -> append('а' + (c - 'а' + shift).mod(32))
                c in 'А'..'Я' -> append('А' + (c - 'А' + shift).mod(32))
                else -> append(c)          // цифры, пробелы, знаки — без изменений
            }
        }
    }
}

class FileProcessorImpl : FileProcessor {

    override fun findFilesByExtension(extension: String, directory: File): List<File> {
        val ext = extension.removePrefix(".").lowercase()
        return directory.walk()
            .filter { it.isFile && it.extension.lowercase() == ext }
            .toList()
    }

    override fun encryptFiles(files: List<File>, encryptor: Encryptor) {
        files.forEach { file ->
            val encrypted = encryptor.encrypt(file.readText())
            // Зашифрованные данные пишем в новый файл: note.txt -> note.enc.txt
            val encFile = File(file.parentFile, "${file.nameWithoutExtension}.enc.${file.extension}")
            encFile.writeText(encrypted)
        }
    }

    override fun moveToBackup(files: List<File>, backupDir: File, base: File) {
        files.forEach { file ->
            if (!file.exists()) return@forEach
            val relative = file.relativeTo(base)
            val dest = backupDir.resolve(relative.path)
            dest.parentFile.mkdirs()
            file.copyTo(dest, overwrite = true)
            file.delete()
        }
    }
}

class EncryptionManager(
    private val processor: FileProcessor,
    private val encryptor: Encryptor
) {
    fun encryptFilesInDirectory(directory: File, backupDir: File, extension: String) {
        val files = processor.findFilesByExtension(extension, directory)
        println("Найдено файлов с расширением '$extension': ${files.size}")
        processor.encryptFiles(files, encryptor)
        processor.moveToBackup(files, backupDir, directory)
        println("Шифрование и резервное копирование завершены.")
    }
}

fun main() {
    val workDir = File("workspace/encryptor").apply { mkdirs() }
    val backupDir = File("workspace/encryptor/backup")

    // Тестовые файлы разных типов и уровней вложенности
    listOf(
        "note.txt",
        "sub/data.txt",
        "sub/deep/report.txt",
        "sub/deep/readme.md"
    ).forEach { rel ->
        workDir.resolve(rel).apply {
            parentFile.mkdirs()
            writeText("Секретные данные: $rel")
        }
    }

    EncryptionManager(FileProcessorImpl(), EncryptorImpl(shift = 3))
        .encryptFilesInDirectory(workDir, backupDir, "txt")

    println("\n=== workspace/encryptor ===")
    workDir.walk().forEach { println(it.path) }

    println("\n=== backup ===")
    backupDir.walk().forEach { println(it.path) }
}