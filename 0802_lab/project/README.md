# Список задач — PWA и Android

Список задач с локальным хранением, фильтрами и офлайн-режимом. В Android доступен просмотр снимка через плагин Camera.

## Веб-версия

Требуется Node.js 24 или новее. Из папки проекта:

```powershell
npm.cmd ci
npm.cmd run build
npm.cmd start
```

Откройте `http://127.0.0.1:3000` в Chrome. Для проверки офлайн дождитесь активации Service Worker, остановите сервер и перезагрузите страницу. Браузер может предложить установить PWA.

## Android APK

Укажите путь к JDK 21 в `JAVA_HOME` и путь к Android SDK в `ANDROID_HOME`. Установите Android SDK Platform 36 и Build-Tools 35.0.0. Если открываете проект в Android Studio, выберите JDK 21 в настройках Gradle.

```powershell
npm.cmd ci
npm.cmd run capacitor-build
cd android
.\gradlew.bat :app:assembleDebug
```

APK появится в `android/app/build/outputs/apk/debug/app-debug.apk` относительно корня проекта. Для открытия в Android Studio из корня проекта выполните `npm.cmd run capacitor-open`.

## Структура

- `web/` — HTML, CSS, JS, Web App Manifest, Service Worker и иконки.
- `scripts/build.mjs` — сборка автономного веб-набора в `www/`.
- `android/` — проект Capacitor для Android Studio.
- `capacitor.config.json` — параметры гибридного приложения.

[Отчёт](../README.md) · [Сравнение технологий](../comparison.md) · [Лицензия MIT](LICENSE)
