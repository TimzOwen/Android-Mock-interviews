# Speechify

Speechify is a modern Android application built with **Jetpack Compose**, focusing on clean architecture and best practices. It demonstrates the use of **Koin** for dependency injection, **MVVM** pattern, and **Ktor** (prepared for networking) to display a list of articles.

## 🚀 Features

- **Jetpack Compose UI**: A fully declarative UI built using modern Android components.
- **MVVM Architecture**: Clean separation of concerns between UI, State management, and Data.
- **Dependency Injection**: Using **Koin** for lightweight and easy-to-use DI.
- **State Management**: Using `StateFlow` and `collectAsState` for reactive UI updates.
- **Mock Data Layer**: Repository currently serves mock data with simulated network delay.

## 🛠️ Tech Stack

- **Kotlin**: Primary programming language (v2.2.10).
- **Jetpack Compose**: Modern toolkit for building native UI.
- **Koin**: Pragmatic lightweight dependency injection framework.
- **Ktor Client**: Prepared for asynchronous HTTP requests.
- **Coroutines & Flow**: Handling background tasks and reactive data streams.
- **Material3**: Following the latest Material Design guidelines.

## 📁 Project Structure

```text
app/src/main/java/com/timzowen/sheepify/
├── data/              # Data models (Article)
├── di/                # Koin modules and DI configuration
├── repository/        # Data fetching logic (ArticleRepository)
├── ui/
│   ├── screens/       # Compose Screens, ViewModels, and UI States
│   └── theme/         # Material Theme definitions
└── Speechify.kt       # Application class (Koin initialization)
```

## ⚙️ Setup and Installation

1. Clone the repository.
2. Open the project in **Android Studio (Ladybug or newer)**.
3. Sync the project with Gradle files.
4. Run the app on an emulator or a physical device (min SDK 24).

## 🧪 Testing

- **Unit Tests**: Found in `app/src/test`.
- **Instrumentation Tests**: Found in `app/src/androidTest`.

Run tests via terminal:
```bash
./gradlew test
./gradlew connectedAndroidTest
```

## 📝 License

This project is licensed under the MIT License.
