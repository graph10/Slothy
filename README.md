# Slothy — Трекер шагов и активности

<p align="center">
  <img src="app/src/main/res/drawable/sloth_mascot.png" width="120" alt="Slothy Mascot"/>
</p>

<p align="center">
  <b>Персональный трекер шагов для Android</b><br>
  Современное Android-приложение для подсчета шагов, отслеживания активности и ежедневной статистики.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Kotlin-2.1.0-blue?logo=kotlin" alt="Kotlin"/>
  <img src="https://img.shields.io/badge/Jetpack%20Compose-Material3-green?logo=android" alt="Compose"/>
  <img src="https://img.shields.io/badge/minSdk-26-orange" alt="Min SDK"/>
  <img src="https://img.shields.io/badge/targetSdk-35-blue" alt="Target SDK"/>
</p>

---

# О проекте

**Slothy** — Android-приложение для подсчета шагов и отслеживания физической активности.

Приложение использует аппаратный датчик шагов устройства, работает в фоновом режиме через Foreground Service и отображает текущую статистику в постоянном уведомлении.

Проект создан как pet-проект для изучения современных Android-технологий и практической работы с:

- Jetpack Compose
- Kotlin
- MVVM
- Clean Architecture
- Android Sensors API
- Foreground Service
- Room Database
- DataStore

---

# Возможности

✅ Подсчет шагов в реальном времени

✅ Работа в фоне через Foreground Service

✅ Постоянное уведомление с текущей статистикой

✅ Подсчет шагов на основе акселерометра

✅ Подсчет дистанции

✅ Подсчет сожженных калорий

✅ Ежедневная цель по шагам

✅ Локальное хранение данных

✅ Современный интерфейс на Jetpack Compose

✅ Темная тема

---

# Технологический стек

| Категория | Технология |
|----------|------------|
| Язык | Kotlin |
| UI | Jetpack Compose |
| Дизайн | Material 3 |
| Архитектура | MVVM + Clean Architecture |
| Dependency Injection | Hilt |
| База данных | Room |
| Настройки | DataStore |
| Асинхронность | Coroutines + Flow |
| Навигация | Navigation Compose |
| Сенсоры | SensorManager |
| Фоновые задачи | Foreground Service |

---

# Архитектура проекта

```text
app/
├── data/
│   ├── repository/
│   ├── local/
│   └── datastore/
├── domain/
│   ├── model/
│   ├── repository/
│   └── usecase/
├── presentation/
│   ├── screens/
│   ├── components/
│   └── viewmodel/
├── service/
│   └── StepForegroundService
├── sensors/
│   └── StepSensorManager
├── di/
└── MainActivity.kt
```

---

# Работа шагомера

риложение использует данные акселерометра устройства:

```kotlin
Sensor.TYPE_ACCELEROMETER
```

Алгоритм анализирует изменение ускорения по осям устройства и определяет шаги пользователя на основе пороговых значений и фильтрации шумов.

Каждый обнаруженный шаг:

Увеличивает счетчик шагов.
Обновляет статистику активности.
Пересчитывает дистанцию.
Пересчитывает калории.
Обновляет уведомление.
Сохраняет данные локально.

---

# Foreground Service

Для непрерывного подсчета шагов используется Foreground Service.

Преимущества:

- работа после закрытия приложения;
- защита от остановки системой;
- постоянное уведомление;
- сохранение статистики.

---

# Уведомление

Приложение отображает активное уведомление:

```text
👣 Шаги: 6352
🚶 Дистанция: 4.8 км
🔥 Калории: 247 ккал
```

Уведомление обновляется автоматически при изменении количества шагов.

---

# Разрешения

```xml
<uses-permission android:name="android.permission.ACTIVITY_RECOGNITION" />
<uses-permission android:name="android.permission.POST_NOTIFICATIONS" />
<uses-permission android:name="android.permission.FOREGROUND_SERVICE" />
```

---

# Скриншоты

## Главный экран

<img src="screenshots/home.png" width="300"/>


## Статистика

<img src="screenshots/stats.png" width="300"/>

---

# Сборка проекта

### Клонирование

```bash
git clone https://github.com/yourusername/slothy.git
cd slothy
```

### Сборка Debug APK

```bash
./gradlew assembleDebug
```

### Сборка Release APK

```bash
./gradlew assembleRelease
```

---

# Минимальные требования

- Android 8.0 (API 26)
- Android Studio Narwhal / Ladybug или новее
- JDK 17+
- Android SDK 35

---

# Автор

**Roman**

Software Developer

---

<p align="center">
  Сделано с ❤️ и Kotlin
</p>

<p align="center">
  Каждый шаг имеет значение.
</p>
