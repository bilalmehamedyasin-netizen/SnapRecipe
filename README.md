#  SnapRecipe

**SnapRecipe** is a modern Android application that transforms your food 
photography into culinary inspiration. Using the power of Gemini AI, it analyzes your food images to instantly generate detailed recipes, including ingredients, step-by-step instructions, and creative variations.

[![Kotlin](https://img.shields.io/badge/Kotlin-2.0.21-blue.svg?style=flat&logo=kotlin)](https://kotlinlang.org)
[![Android](https://img.shields.io/badge/Platform-Android-green.svg?style=flat&logo=android)](https://www.android.com)
[![Compose](https://img.shields.io/badge/UI-Jetpack%20Compose-4285F4.svg?style=flat&logo=jetpackcompose)](https://developer.android.com/jetpack/compose)

---

##  Features

-  **Smart Analysis**: Take a photo or upload an image of any dish to get an instant recipe.
-  **AI-Powered**: Leverages the Gemini 3.0 Flash model for high-accuracy dish identification and recipe generation.
-  **Multilingual Support**: Generate recipes in English, Swahili, French, or Spanish.
-  **Pro Chef Insights**: Get exact quantities, clear instructions, and expert variations for every dish.
-  **Modern UI**: A sleek, dark-themed interface built entirely with Jetpack Compose and Material 3.

##  Screenshots

|                  Home & Selection                  |                     Recipe Result                     |
|:--------------------------------------------------:|:-----------------------------------------------------:|
| <img src="screenshots/home_screen.jpg" width="250"> | <img src="screenshots/result_screen.jpg" width="250"> |

---

##  Tech Stack

- **Language**: [Kotlin](https://kotlinlang.org/)
- **UI Framework**: [Jetpack Compose](https://developer.android.com/jetpack/compose)
- **Design System**: [Material 3](https://m3.material.io/)
- **Networking**: [Retrofit](https://square.github.io/retrofit/) & [OkHttp](https://square.github.io/okhttp/)
- **Image Processing**: AI-driven analysis via Google Gemini API
- **Concurrency**: [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-overview.html) & Flow
- **Dependency Management**: Gradle Version Catalog (libs.versions.toml)

---

## ️ Architecture

SnapRecipe follows the **MVVM (Model-View-ViewModel)** architectural pattern, ensuring a clean separation of concerns and a scalable codebase:

- **UI (View)**: Composable screens and components using Material 3.
- **ViewModel**: Manages UI state and business logic using `viewModelScope`.
- **Repository**: Handles data operations and communicates with the Gemini API.
- **Data Source**: Retrofit-powered API service for interacting with Google's generative language models.

---

## ️ Setup & Installation

### Prerequisites

- Android Studio Koala (or newer)
- Android SDK 24+
- A Google AI (Gemini) API Key

### Getting Started

1.  **Clone the repository**:
    ```bash
    git clone https://github.com/yourusername/SnapRecipe.git
    ```
2.  **Obtain a Gemini API Key**:
    - Visit the [Google AI Studio](https://aistudio.google.com/) and generate a free API key.
3.  **Configure the API Key**:
    - Open `app/src/main/java/com/example/snaprecipe/utils/Constants.kt`.
    - Replace the empty `API_KEY` string with your key:
      ```kotlin
      const val API_KEY = "YOUR_GEMINI_API_KEY_HERE"
      ```
4.  **Build and Run**:
    - Sync the project with Gradle files.
    - Run the `:app` module on your device or emulator.

---

##  Deployment (CI/CD)

This project is configured with GitHub Actions for automated builds:

1.  Push your code to GitHub.
2.  Go to **Actions** > **Android APK CI**.
3.  Click **Run workflow**.
4.  Once completed, download the `snaprecipe-debug-apk` artifact from the run summary.

---

##  Roadmap

- [ ] Save favorite recipes locally (Room Database).
- [ ] Voice-guided cooking instructions.
- [ ] Shopping list generation from ingredients.
- [ ] Integration with grocery delivery services.

## License

```text
Copyright 2024 SnapRecipe Team

Licensed under the Apache License, Version 2.0 (the "License");
you may not use this file except in compliance with the License.
You may obtain a copy of the License at

    http://www.apache.org/licenses/LICENSE-2.0
```

---
*Developed with ️ for food lovers.*
