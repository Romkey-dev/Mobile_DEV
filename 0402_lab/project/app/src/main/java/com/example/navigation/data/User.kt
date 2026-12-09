package com.example.navigation.data

/** Данные профиля. [id] используется как аргумент навигации. */
data class User(
    val id: Int,
    val name: String,
    val age: Int,
    val city: String,
    val email: String,
    val bio: String
)

internal val SampleUsers = listOf(
    User(1, "Алексей Смирнов", 25, "Москва", "alex@example.com", "Разрабатывает мобильные приложения."),
    User(2, "Мария Иванова", 30, "Санкт-Петербург", "maria@example.com", "Проектирует пользовательские интерфейсы."),
    User(3, "Иван Петров", 22, "Казань", "ivan@example.com", "Изучает Kotlin и Android."),
    User(4, "Анна Соколова", 27, "Ставрополь", "anna@example.com", "Занимается веб-разработкой."),
    User(5, "Дмитрий Волков", 24, "Пермь", "dmitry@example.com", "Тестирует мобильные приложения."),
    User(6, "Елена Орлова", 29, "Уфа", "elena@example.com", "Ведёт проекты по цифровому образованию."),
    User(7, "Никита Кузнецов", 26, "Томск", "nikita@example.com", "Разрабатывает сервисы на стороне сервера."),
    User(8, "Дарья Морозова", 28, "Воронеж", "daria@example.com", "Создаёт дизайн-системы и прототипы."),
    User(9, "Павел Семёнов", 23, "Самара", "pavel@example.com", "Автоматизирует проверки приложений."),
    User(10, "Ольга Новикова", 31, "Иркутск", "olga@example.com", "Анализирует требования к продуктам.")
)
