# Slothy - Walking & Activity Tracker

<p align="center">
  <img src="app/src/main/res/drawable/sloth_mascot.png" width="120" alt="Slothy Mascot"/>
</p>

<p align="center">
  <b>Your friendly walking companion</b><br>
  A modern Android walking and activity tracker built with Jetpack Compose
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Kotlin-2.1.0-blue.svg?style=flat&logo=kotlin" alt="Kotlin"/>
  <img src="https://img.shields.io/badge/Jetpack%20Compose-2024.12.01-green.svg?style=flat&logo=android" alt="Jetpack Compose"/>
  <img src="https://img.shields.io/badge/Material%203-latest-purple.svg?style=flat" alt="Material 3"/>
  <img src="https://img.shields.io/badge/minSdk-26-orange.svg?style=flat&logo=android" alt="Min SDK"/>
  <img src="https://img.shields.io/badge/targetSdk-35-blue.svg?style=flat&logo=android" alt="Target SDK"/>
</p>

---

## Features

- **Home Dashboard** - Beautiful animated circular progress showing daily steps, distance, calories, and streak
- **Analytics** - Interactive bar charts and line charts with daily, weekly, and monthly views
- **Goals** - Set daily step goals (5K, 8K, 10K, 15K) with progress tracking and achievements
- **Settings** - Generate realistic activity data, customize theme (Light/Dark/System), manage profile
- **Clean Architecture** - MVVM pattern with domain, data, and presentation layers
- **Offline First** - Full offline functionality with Room database and DataStore preferences
- **REST API Integration** - Network layer demonstration using jsonplaceholder.typicode.com
- **Beautiful Animations** - Smooth transitions, animated counters, chart animations, and shimmer loading
- **Material 3 Design** - Modern UI with dynamic theming and responsive components

---

## Tech Stack

| Category | Technology |
|----------|-----------|
| Language | Kotlin 2.1.0 |
| UI Framework | Jetpack Compose (BOM 2024.12.01) |
| Design System | Material 3 |
| Architecture | MVVM + Clean Architecture |
| Dependency Injection | Hilt 2.52 |
| Local Database | Room 2.6.1 |
| Preferences | DataStore |
| Networking | Retrofit 2.11 + OkHttp 4.12 |
| Serialization | Kotlinx Serialization |
| Async | Kotlin Coroutines + Flow |
| Navigation | Jetpack Navigation Compose |
| Image Loading | Coil |

---

## Architecture

```
app/
├── core/
│   ├── common/           # Common utilities (Result wrapper)
│   ├── network/          # Retrofit, API service, DTOs
│   ├── database/         # Room database, DAOs, Entities
│   ├── datastore/        # Preferences DataStore
│   └── theme/            # Material 3 theme, colors, typography
├── domain/
│   ├── model/            # Domain models (Activity, Goals, Achievements, User)
│   └── repository/       # Repository interfaces
├── data/
│   ├── repository/       # Repository implementations
│   └── mapper/           # DTO/Entity to Domain mappers
├── di/
│   ├── AppModule.kt      # App-level dependencies
│   ├── DatabaseModule.kt # Room database module
│   ├── NetworkModule.kt  # Retrofit module
│   └── RepositoryModule.kt # Repository bindings
├── presentation/
│   ├── navigation/       # Bottom navigation setup
│   ├── components/       # Reusable UI components
│   │   ├── AnimatedCounter.kt
│   │   ├── CircularProgress.kt
│   │   ├── StatCard.kt
│   │   ├── BarChart.kt
│   │   ├── LineChart.kt
│   │   ├── GoalCard.kt
│   │   ├── AchievementBadge.kt
│   │   └── ShimmerLoading.kt
│   └── screens/
│       ├── home/         # Home dashboard
│       ├── analytics/    # Statistics and charts
│       ├── goals/        # Goal setting and achievements
│       └── settings/     # Data generation and preferences
├── SlothyApplication.kt  # Application class
└── MainActivity.kt       # Entry point
```

---

## Screenshots

### Home Dashboard
- Animated circular progress showing today's steps
- Summary cards for distance, calories, and goal progress
- Motivational messages and streak badges
- Sloth mascot illustration

### Analytics
- Interactive bar charts for daily and weekly views
- Smooth line chart for monthly trend
- Summary statistics (total, average, best)
- Tab-based navigation between time periods

### Goals
- Goal selection cards (5K, 8K, 10K, 15K steps)
- Progress indicators with percentage completion
- Achievement badges with lock/unlock states
- Streak tracking and celebration

### Settings
- Profile management with avatar
- Activity data generation with natural fluctuations
- Theme selection (Light, Dark, System)
- Data management (clear all data)

---

## Getting Started

### Prerequisites

- Android Studio Ladybug (2024.2.1) or newer
- JDK 17 or higher
- Android SDK 35
- Minimum device/emulator running Android 8.0 (API 26)

### Installation

1. Clone the repository:
```bash
git clone https://github.com/yourusername/slothy.git
cd slothy
```

2. Open in Android Studio:
   - Select "Open an existing project"
   - Choose the `slothy` directory
   - Let Gradle sync complete

3. Run the app:
   - Connect an Android device or start an emulator
   - Click the Run button (Shift + F10)

---

## Project Structure Details

### Clean Architecture

The project follows **Clean Architecture** principles with three main layers:

**Domain Layer** (`domain/`)
- Contains business logic and rules
- Defines repository interfaces
- Pure Kotlin with no Android dependencies
- Contains domain models: `ActivityDay`, `ActivityWeek`, `UserGoals`, `Achievement`, `UserProfile`

**Data Layer** (`data/`)
- Implements repository interfaces
- Handles data operations (Room, Retrofit, DataStore)
- Contains mappers for converting between DTO/Entity and Domain models

**Presentation Layer** (`presentation/`)
- Jetpack Compose UI components
- ViewModels with StateFlow for state management
- Navigation setup with animated transitions

### Dependency Injection

Hilt is used throughout the project:
- `AppModule` - Provides PreferencesDataStore
- `DatabaseModule` - Provides Room database and DAOs
- `NetworkModule` - Provides Retrofit API service
- `RepositoryModule` - Binds repository interfaces to implementations

### Networking

The app uses [jsonplaceholder.typicode.com](https://jsonplaceholder.typicode.com) to demonstrate:
- GET requests with coroutines
- Error handling with sealed classes
- Loading states and network exceptions
- JSON serialization with Kotlinx Serialization

**Note:** Walking activity data is stored locally and NOT sent to any server.

---

## Data Generation Algorithm

The Settings screen allows generating realistic walking data:

1. Enter your target daily steps (e.g., 10000)
2. The app generates 31 days of data with:
   - Natural daily fluctuations (Gaussian distribution, ±12%)
   - Weekend reduction pattern (slightly lower activity)
   - Gradual improvement trend over time
   - Steps converted to distance (0.762m per step) and calories (0.045 cal per step)

Example generated data for 10,000 target:
```
Day 1:  9,847 steps
Day 2: 10,234 steps
Day 3:  8,912 steps (weekend)
Day 4: 11,056 steps
Day 5:  9,678 steps
...
```

---

## Custom UI Components

### AnimatedCounter
Smooth number animation from 0 to target value with customizable duration.

### CircularProgress
Custom Canvas-based circular progress indicator with gradient colors and animated sweep.

### BarChart
Custom animated bar chart with rounded corners and value labels.

### LineChart
Custom smooth line chart with area fill and animated point drawing.

### ShimmerLoading
Skeleton loading animation with gradient shimmer effect.

---

## Theming

The app supports three theme modes:
- **Light** - Warm beige background with orange primary
- **Dark** - Deep navy background with orange primary
- **System** - Follows device theme settings

Custom color palette:
- Primary: Warm Orange (`#FF8C42`)
- Secondary: Soft Green (`#6BCB77`)
- Tertiary: Soft Blue (`#7B8CDE`)
- Background: Light Beige (`#F5F0EB`) / Dark Navy (`#1A1A2E`)

---

## Building for Production

```bash
# Build release APK
./gradlew assembleRelease

# Build release AAB (for Play Store)
./gradlew bundleRelease
```

The release build includes:
- Code shrinking with R8
- Resource shrinking
- ProGuard optimization rules
- Shrunken APK size

---

## Future Enhancements

- [ ] Real-time step counting using Android Health Connect API
- [ ] Push notifications for daily reminders
- [ ] Cloud backup and sync
- [ ] Social features (friends leaderboard)
- [ ] Custom goals beyond presets
- [ ] Export data to CSV
- [ ] Widget support for home screen
- [ ] Wear OS companion app

---

## License

```
MIT License

Copyright (c) 2024 Slothy

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
```

---

## Acknowledgments

- Sloth mascot illustrations generated with AI
- Icons from Material Design Icons
- Demo API from [JSONPlaceholder](https://jsonplaceholder.typicode.com)
- Built with modern Android development practices

---

<p align="center">
  Made with care for a healthier, happier you
</p>

<p align="center">
  Take it slow, like a sloth. Every step counts!
</p>
