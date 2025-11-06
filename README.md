# 🍽️ DishCovery : Recipe Finder App

**A Modern Recipe Finder Android App Built with MVI Architecture**

DishCovery is a sleek and intuitive recipe finder application that demonstrates modern Android development practices using the Model-View-Intent (MVI) architectural pattern. The app leverages TheMealDB API to provide users with a vast collection of recipes from around the world.


## 📱 Screenshots

![alt text](dishcoveryproject.png)

## ✨ Features

- 🎲 **Random Recipe Discovery** - Get a random recipe from the extensive TheMealDB database
- 🔍 **Smart Recipe Search** - Search for recipes using keywords
- 🔤 **Alphabetical Search** - Find recipes by their first letter
- 📱 **Modern UI** - Clean and intuitive user interface built with Jetpack Compose
- 🏗️ **MVI Architecture** - Robust and scalable architecture pattern for better state management
- 🚀 **Kotlin-First** - Written entirely in Kotlin for better performance and maintainability

## 🏛️ Architecture

This project follows the **Model-View-Intent (MVI)** architectural pattern, which provides:

- **Unidirectional Data Flow**: Clear and predictable state management
- **Immutable State**: Prevents bugs and makes the app more reliable
- **Reactive Programming**: Better user experience with reactive UI updates

### Architecture Components

```
├── 📁 data/
│   ├── model/          # Data models (Meal, MealResponse)
│   └── network/        # API client (MealApiClient)
├── 📁 ui/
│   ├── components/     # Reusable UI components
│   ├── screens/        # App screens
│   ├── theme/          # App theming
│   └── viewmodel/      # MVI implementation
│       ├── RecipeViewModel.kt
│       ├── RecipeViewState.kt
│       └── RecipeViewIntent.kt
```

## 🛠️ Tech Stack

### Core Technologies
- **Kotlin** - Primary programming language
- **Jetpack Compose** - Modern Android UI toolkit
- **Android Architecture Components** - ViewModel, Lifecycle

### Networking & Serialization
- **Ktor Client** - HTTP client for API calls
- **Kotlinx Serialization** - JSON serialization/deserialization
- **Gson** - Additional JSON processing

### Image Loading
- **Coil** - Modern image loading library for Compose

### API
- **TheMealDB API** - Comprehensive recipe database
  - Base URL: `https://themealdb.com/`
  - Free tier with extensive recipe collection

## 📋 Requirements

- **Android API Level**: 31 (Android 12) or higher
- **Target SDK**: 36
- **Kotlin Version**: 2.0.21
- **Gradle Version**: 8.13.0

## 🚀 Getting Started

### Prerequisites
- Android Studio Hedgehog or later
- JDK 11 or higher
- Android SDK 36

### Installation

1. **Clone the repository**
   ```bash
   git clone https://gitlab.com/skp3214/dishcovery.git
   cd dishcovery
   ```

2. **Open in Android Studio**
   - Open Android Studio
   - Select "Open an existing project"
   - Navigate to the cloned directory and select it

3. **Build and Run**
   - Wait for Gradle sync to complete
   - Connect an Android device or start an emulator
   - Click the "Run" button or press `Ctrl+R`

## 🎯 How It Works

### MVI Pattern Implementation

1. **View (Compose UI)** - Renders the current state and sends user intents
2. **Intent (RecipeViewIntent)** - Represents user actions
3. **Model (RecipeViewModel)** - Processes intents and updates state

```kotlin
// User Intent
sealed class RecipeViewIntent {
    object LoadRandomRecipe : RecipeViewIntent()
    data class SearchRecipes(val query: String) : RecipeViewIntent()
}

// View State
sealed class RecipeViewState {
    object Loading: RecipeViewState()
    data class Success(val recipes: List<Meal>): RecipeViewState()
    data class Error(val message: String): RecipeViewState()
}
```

### API Integration

The app integrates with TheMealDB API to fetch:
- Random recipes
- Recipe search results
- Detailed recipe information including ingredients and instructions

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request. For major changes, please open an issue first to discuss what you would like to change.


⭐ **Star this repository if you found it helpful!**

Built with ❤️ using Kotlin and Jetpack Compose