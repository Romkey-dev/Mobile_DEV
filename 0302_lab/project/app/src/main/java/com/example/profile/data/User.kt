package com.example.profile.data

/** Начальные данные демонстрационного профиля. */
data class User(
    val name: String = "Алексей Смирнов",
    val status: String = "Занимаюсь мобильной разработкой",
    val followers: Int = 128
)
