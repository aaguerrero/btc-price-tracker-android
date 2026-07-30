# 🚀 BTC Price Tracker Android

> Android application built with Kotlin that demonstrates modern Android development practices using MVVM architecture, Retrofit and REST API integration to retrieve real-time Bitcoin market data.

---

## 📱 Project Overview

BTC Price Tracker is an Android application that retrieves real-time Bitcoin prices through a REST-based architecture.

The project was developed to strengthen my Android development skills while applying software engineering principles such as layered architecture, separation of responsibilities, MVVM, asynchronous programming with Kotlin Coroutines and REST API integration.

The architecture was designed to keep the mobile client independent from external providers by using a repository-based approach, allowing future integration with additional services without impacting the presentation layer.

---

## ✨ Features

- Display real-time Bitcoin market prices
- REST API communication using Retrofit and OkHttp
- MVVM architectural pattern
- Repository pattern for data access
- Asynchronous programming with Kotlin Coroutines
- Clean separation between UI, business logic and data access
- Lightweight and responsive Android application

---

## 🛠 Tech Stack

| Technology | Purpose |
|------------|---------|
| Kotlin | Android Development |
| Android Studio | IDE |
| Retrofit | REST API Client |
| OkHttp | HTTP Client |
| Kotlin Coroutines | Asynchronous Programming |
| ViewModel | UI State Management |
| MVVM | Architectural Pattern |
| Repository Pattern | Data Layer |
| CoinGecko API | Cryptocurrency Market Data |

---

## 🏛 Architecture

This project follows the MVVM (Model-View-ViewModel) architecture to promote separation of concerns, maintainability and scalability.

```text
UI Layer
    ↓
ViewModel
    ↓
Repository
    ↓
Retrofit / OkHttp
    ↓
CoinGecko API
```

---

## 📂 Project Structure

```text
app/
└── src/main/java/com.angel.appricecrypto
    ├── data
    │   ├── api
    │   ├── model
    │   └── repository
    ├── ui
    │   └── view
    └── viewmodel
```

### Package Responsibilities

| Package | Responsibility |
|---------|----------------|
| data/api | Retrofit configuration and REST interfaces |
| data/model | Data models for API responses |
| data/repository | Handles communication between API and ViewModel |
| ui/view | Android screens and UI components |
| viewmodel | Business logic and UI state management |

---

## 🔌 API Integration

The application communicates with REST services using Retrofit and OkHttp.

The architecture supports communication with:

- Backend REST API
- CoinGecko Public API

This approach keeps the mobile application independent from external providers and allows the backend to evolve without affecting the client application.

---

## 📸 Screenshots

![BTC Price Tracker Screenshot](./screenshots/btc-price-screen1.png)
![BTC Price Tracker Screenshot](./screenshots/btc-price-screen2.png)

---

## 🧠 What I Learned

Throughout this project I gained practical experience with:

- Kotlin Android development
- MVVM architecture
- Repository pattern
- REST API integration
- Retrofit and OkHttp
- Kotlin Coroutines
- ViewModel
- Clean Architecture concepts
- Separation of responsibilities
- Mobile application architecture

---

## 🎯 Why I Built This Project

Coming from an enterprise software and database background, I developed this project as part of my transition into modern mobile application development.

Starting with no previous Kotlin experience, I studied Android fundamentals and progressively refactored the application to adopt a cleaner architecture based on MVVM and the Repository pattern.

More than a simple cryptocurrency application, this project represents an important milestone in my transition toward modern software engineering practices.

---

## 🚀 Future Improvements

- Support multiple cryptocurrencies
- Historical price charts
- Push notifications for price alerts
- Local persistence using Room Database
- Material Design 3
- Unit Testing
- GitHub Actions CI/CD
- Dockerized backend integration

---

## ⚙️ Getting Started

### Requirements

- Android Studio
- Android SDK
- Kotlin

### Run the project

1. Clone the repository.
2. Open the project in Android Studio.
3. Sync Gradle dependencies.
4. Run the application.

---

## 👨‍💻 About the Author

**Angel Guerrero**

Software Engineer focused on Backend Development, Mobile Applications and Enterprise Integration.

Passionate about designing scalable solutions, learning modern technologies and continuously improving through hands-on projects.

This repository is part of my software engineering portfolio.

