# Отчёт по лабораторной работе № 1

- **Тема** — установка среды разработки и запуск первого мобильного приложения на Jetpack Compose.
- **Дисциплина** — «Программирование мобильных устройств».
- **Студент** — Ляхов Роман Андреевич.
- **Группа** — ПИН-б-о-24-2, 3 курс.
- **Дата** — 9 декабря 2026 года.

## Цель работы

Настроить среду разработки для Android, создать экран на Jetpack Compose и проверить его на виртуальном устройстве.

## Ход работы

1. Установлены Android Studio, JDK 17, Android SDK, Platform-Tools и Android Emulator. В диспетчере устройств создан виртуальный Pixel 6 с Android 14 (API 34).
2. В Android Studio создан проект по шаблону **Empty Activity** с Kotlin и Jetpack Compose. Минимальный API приложения — 24.
3. В файле `MainActivity.kt` доработана функция `Greeting`. Добавлены заголовок «Моё первое приложение», ФИО и группа. Элементы размещены в `Column`. Фон и отступы заданы через `Modifier`, а цвет текста — параметром `color`. Для главного экрана и темы добавлены комментарии KDoc.

## Проверка на эмуляторе

Команда `gradlew.bat :app:assembleDebug :app:testDebugUnitTest` завершилась успешно. Debug APK установлен через ADB на Pixel 6 с Android 14 (API 34). После запуска на экране проверены заголовок, ФИО и группа.

![Главный экран приложения на Pixel 6](screenshots/main_screen.png)

## Сложности и решения

При первоначальной настройке эмулятор не обнаруживал аппаратное ускорение. В Windows включён компонент Windows Hypervisor Platform. Повторная проверка распознала WHPX и подключённый виртуальный Pixel 6.

## Что удалось изучить

- В Compose интерфейс описывается функциями Kotlin с аннотацией `@Composable`.
- `Modifier` задаёт размеры, фон и отступы. Порядок его операций влияет на результат.
- `@Preview` показывает отдельную Compose-функцию в Android Studio.
- Минимальный API проекта указывает, с какой версии Android можно устанавливать приложение, а API эмулятора определяет версию Android для проверки.

## Вывод

Создано первое Android-приложение на Kotlin и Jetpack Compose. Оформление главного экрана задано в коде Compose, а данные студента передаются в функцию `Greeting` через параметры.

## Источники

- [Начало работы с Jetpack Compose](https://developer.android.com/develop/ui/compose/documentation)
- [Модификаторы Compose](https://developer.android.com/develop/ui/compose/modifiers)
- [Виртуальные устройства Android](https://developer.android.com/studio/run/managing-avds)
