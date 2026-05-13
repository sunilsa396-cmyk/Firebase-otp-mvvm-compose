# Firebase OTP Authentication - Kotlin MVVM Compose

Modern Android Firebase Phone OTP Authentication using:

- Kotlin
- MVVM Architecture
- Jetpack Compose
- Firebase Authentication
- Coroutines
- StateFlow
- Repository Pattern

---

# Features

✅ Firebase Phone OTP Authentication  
✅ MVVM Architecture  
✅ Kotlin Coroutines  
✅ StateFlow  
✅ Repository Pattern  
✅ Jetpack Compose UI  
✅ Clean Architecture Structure  
✅ Modern Android Development

---

# Tech Stack

- Kotlin
- Jetpack Compose
- Firebase Authentication
- Coroutines
- StateFlow
- ViewModel
- Material 3

---

# Project Structure

```text
com.womenssaloon99.womenssaloon99

├── data
│   └── repository
│       └── AuthRepository.kt
│
├── utils
│   └── AuthState.kt
│
├── viewmodel
│   └── AuthViewModel.kt
│
├── MainActivity.kt
```

---

# Firebase Setup

## 1. Create Firebase Project

Go to:

https://console.firebase.google.com

---

## 2. Add Android App

Package Name:


---

## 3. Enable Phone Authentication

Firebase Console:

```text
Authentication
→ Sign-in Method
→ Phone
→ Enable
```

---

## 4. Add SHA1 & SHA256

Run:

```bash
gradlew signingReport
```

Add fingerprints in Firebase Project Settings.

---

## 5. Download google-services.json

Place file inside:

```text
app/google-services.json
```

---

# Dependencies

```kotlin
implementation(platform("com.google.firebase:firebase-bom:33.1.0"))

implementation("com.google.firebase:firebase-auth-ktx")

implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")

implementation("org.jetbrains.kotlinx:kotlinx-coroutines-play-services:1.8.1")
```

---

# Architecture

```text
UI (Compose)
    ↓
ViewModel
    ↓
Repository
    ↓
Firebase SDK
```

---

# Screens

- Phone Number Screen
- OTP Verification Screen

---

# Learning Concepts

This project demonstrates:

- MVVM Architecture
- Firebase Authentication
- Coroutines
- callbackFlow
- StateFlow
- Repository Pattern
- Compose State Management

---

# Clone Project

```bash
git clone https://github.com/sunilsa396-cmyk/Firebase-otp-mvvm-compose.git
```

---

# Author

Sunil S A

---

# License

This project is for learning and educational purposes.
