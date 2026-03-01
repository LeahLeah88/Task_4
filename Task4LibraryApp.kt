import kotlin.math.roundToInt

// Класс для представления книги
data class Book(
    var title: String = "",
    var author: String = "",
    var rating: Double = 0.0
) {
    init {
        require(rating in 0.0..5.0) { "Рейтинг должен быть от 0 до 5" }
    }
    
    fun printInfo() {
        println("📚 '$title'")
        println("   Автор: $author")
        println("   Рейтинг: ${"★".repeat(rating.roundToInt())}${"☆".repeat(5 - rating.roundToInt())} ($rating/5)")
        println("-".repeat(40))
    }
}

// Класс для управления библиотекой
class Library {
    private val books = mutableListOf<Book>()
    
    // 1. Добавление книги с использованием apply
    fun addBook(title: String, author: String, rating: Double = 0.0): Book {
        val newBook = Book().apply {
            this.title = title
            this.author = author
            this.rating = rating.coerceIn(0.0, 5.0)
        }
        
        books.add(newBook)
        println("✅ Книга '$title' добавлена в библиотеку")
        return newBook
    }
    
    // 2. Удаление книги с использованием let
    fun removeBook(title: String): Boolean {
        return books.find { it.title.equals(title, ignoreCase = true) }?.let { book ->
            books.remove(book)
            println("❌ Книга '$title' удалена из библиотеки")
            true
        } ?: run {
            println("⚠️ Книга '$title' не найдена")
            false
        }
    }
    
    // 3. Поиск книги по названию с использованием filter и find
    fun searchByTitle(title: String): List<Book> {
        val foundBooks = books.filter { it.title.contains(title, ignoreCase = true) }
        
        foundBooks.also { 
            if (it.isNotEmpty()) {
                println("🔍 Найдено ${it.size} книг по запросу '$title':")
                it.forEach { book -> book.printInfo() }
            } else {
                println("🔍 Книг по запросу '$title' не найдено")
            }
        }
        
        return foundBooks
    }
    
    // 4. Печать каталога с использованием run
    fun printCatalog() {
        books.run {
            if (isEmpty()) {
                println("📚 Каталог пуст")
            } else {
                println("=".repeat(50))
                println("📚 КАТАЛОГ БИБЛИОТЕКИ (${size} книг)")
                println("=".repeat(50))
                
                forEachIndexed { index, book ->
                    print("${index + 1}. ")
                    book.printInfo()
                }
                
                println("=".repeat(50))
            }
        }
    }
    
    // 5. Получение среднего рейтинга с использованием with
    fun getAverageRating(): Double {
        return with(books) {
            if (isEmpty()) {
                0.0
            } else {
                val average = map { it.rating }.average()
                println("📊 Средний рейтинг всех книг: ${"%.2f".format(average)}/5")
                average
            }
        }
    }
    
    // Дополнительные методы для удобства
    
    fun searchByAuthor(author: String): List<Book> {
        return books.filter { it.author.contains(author, ignoreCase = true) }
            .also { 
                if (it.isNotEmpty()) {
                    println("🔍 Найдено ${it.size} книг автора '$author':")
                    it.forEach { book -> book.printInfo() }
                }
            }
    }
    
    fun getTopRatedBooks(minRating: Double = 4.0): List<Book> {
        return books.filter { it.rating >= minRating }
            .sortedByDescending { it.rating }
            .also {
                if (it.isNotEmpty()) {
                    println("🏆 Топ книги (рейтинг ≥ $minRating):")
                    it.forEach { book -> book.printInfo() }
                }
            }
    }
    
    fun getStatistics() {
        println("\n📈 СТАТИСТИКА БИБЛИОТЕКИ")
        println("Всего книг: ${books.size}")
        
        if (books.isNotEmpty()) {
            val avgRating = books.map { it.rating }.average()
            val maxRating = books.maxByOrNull { it.rating }?.rating ?: 0.0
            val minRating = books.minByOrNull { it.rating }?.rating ?: 0.0
            
            println("Средний рейтинг: ${"%.2f".format(avgRating)}/5")
            println("Максимальный рейтинг: ${"%.1f".format(maxRating)}/5")
            println("Минимальный рейтинг: ${"%.1f".format(minRating)}/5")
            println("Количество авторов: ${books.map { it.author }.distinct().size}")
        }
    }
    
    fun clearLibrary() {
        books.clear().also {
            println("🧹 Библиотека очищена")
        }
    }
    
    // Для тестирования - предзаполнение библиотеки
    fun fillWithSampleData() {
        addBook("Война и мир", "Лев Толстой", 4.8)
        addBook("Преступление и наказание", "Федор Достоевский", 4.7)
        addBook("Мастер и Маргарита", "Михаил Булгаков", 4.9)
        addBook("1984", "Джордж Оруэлл", 4.5)
        addBook("Гарри Поттер и философский камень", "Джоан Роулинг", 4.6)
        addBook("Маленький принц", "Антуан де Сент-Экзюпери", 4.8)
        addBook("Три товарища", "Эрих Мария Ремарк", 4.4)
    }
}

// Интерфейс пользователя
fun showMenu() {
    println("\n" + "=".repeat(50))
    println("📚 УПРАВЛЕНИЕ БИБЛИОТЕКОЙ")
    println("=".repeat(50))
    println("1. Добавить книгу")
    println("2. Удалить книгу")
    println("3. Найти книгу по названию")
    println("4. Найти книгу по автору")
    println("5. Показать все книги")
    println("6. Показать средний рейтинг")
    println("7. Показать топ книги")
    println("8. Показать статистику")
    println("9. Заполнить тестовыми данными")
    println("0. Очистить библиотеку")
    println("-1. Выход")
    println("=".repeat(50))
    print("Выберите действие: ")
}

fun main() {
    val library = Library()
    var running = true
    
    println("🎯 БИБЛИОТЕЧНОЕ ПРИЛОЖЕНИЕ НА KOTLIN")
    
    while (running) {
        showMenu()
        
        when (readLine()?.toIntOrNull()) {
            1 -> {
                print("Введите название книги: ")
                val title = readLine() ?: ""
                print("Введите автора: ")
                val author = readLine() ?: ""
                print("Введите рейтинг (0-5): ")
                val rating = readLine()?.toDoubleOrNull() ?: 0.0
                
                library.addBook(title, author, rating)
            }
            
            2 -> {
                print("Введите название книги для удаления: ")
                val title = readLine() ?: ""
                library.removeBook(title)
            }
            
            3 -> {
                print("Введите название для поиска: ")
                val title = readLine() ?: ""
                library.searchByTitle(title)
            }
            
            4 -> {
                print("Введите автора для поиска: ")
                val author = readLine() ?: ""
                library.searchByAuthor(author)
            }
            
            5 -> library.printCatalog()
            
            6 -> library.getAverageRating()
            
            7 -> {
                print("Введите минимальный рейтинг (по умолчанию 4.0): ")
                val minRating = readLine()?.toDoubleOrNull() ?: 4.0
                library.getTopRatedBooks(minRating)
            }
            
            8 -> library.getStatistics()
            
            9 -> {
                println("📖 Заполняем библиотеку тестовыми данными...")
                library.fillWithSampleData()
            }
            
            0 -> {
                print("Вы уверены, что хотите очистить библиотеку? (y/n): ")
                if (readLine()?.equals("y", ignoreCase = true) == true) {
                    library.clearLibrary()
                }
            }
            
            -1 -> {
                println("👋 Выход из программы")
                running = false
            }
            
            else -> println("❌ Неверный ввод. Попробуйте снова.")
        }
    }
    
    // Финальная статистика
    println("\n" + "=".repeat(50))
    println("📊 ИТОГОВАЯ СТАТИСТИКА")
    library.getStatistics()
    println("=".repeat(50))
}