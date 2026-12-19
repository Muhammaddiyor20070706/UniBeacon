# UniBeacon 📍

**UniBeacon** is a modern Android application designed for university campuses. It enables students and faculty members to locate teachers across campus in real time, check their availability status, and communicate securely using encrypted messaging.

---

## ✨ Features

### 👨‍🏫 Teacher Presence & Location Tracking
- **Real-Time Directory**: Easily search for professors, courses, lecture halls, or office locations.
- **Availability Badges**: Teachers can set and update their real-time availability status:
  - 🟢 `Available`
  - 📘 `In_Class`
  - 🤝 `In_Meeting`
  - 🔴 `Not_Available`
- **Location Status**: View exact office hours, current building, or hall location for faculty members.

### 🔒 Private & Encrypted Messaging
- **Student & Faculty Communication**: Direct 1-on-1 private messaging between students, teachers, and peers.
- **In-Transit Encryption**: All messages are end-to-end encrypted during transit to prevent unauthorized eavesdropping.
- **Memory-Only Relay Servers**: Server infrastructure operates strictly in-memory. No chat logs or sensitive message content are stored on central servers.

### 💾 Local Device Persistence
- **On-Device Storage**: Employs a local SQLite database directly on the user's phone for fast caching, offline directory browsing, and secure local message storage.

---

## 🛠️ Architecture & Tech Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose with Material Design 3 (`Material3`)
- **Target SDK**: Android 15 / API 37 (`compileSdk = 37`, `minSdk = 24`)
- **Build System**: Gradle with Version Catalogs (`libs.versions.toml`)
- **Database**: SQLite / Local On-Device Database
- **Architecture Pattern**: MVVM with Modular Presentation (`Presentation/UI`) and Data Layers (`Data`)

---

## 📁 Project Structure

```text
com.example.unibeacon/
├── Data/
│   ├── Screens.kt            # Navigation destinations & screens
│   └── VisibilityState.kt    # Availability status enum (Available, In_Class, etc.)
├── Presentation/
│   ├── MainConnector.kt      # Main scaffold & screen routing controller
│   └── UI/
│       └── DirectoryUI.kt    # Faculty directory & search screen UI
├── ui/theme/                 # Material 3 Color, Type, and Theme configurations
└── MainActivity.kt           # Main application activity entry point
```

---

## 🚀 Getting Started

### Prerequisites
- **Android Studio**: Jellyfish / Ladybug or newer
- **JDK**: Java 11 or higher
- **Android SDK**: API level 37 (Build Tools matching AGP `9.5.3`)

### Building the Project
1. Clone the repository to your local workspace.
2. Open the project in **Android Studio**.
3. Sync Gradle assets and dependencies.
4. Run the project on an Android Emulator or connected physical device:
   ```bash
   ./gradlew assembleDebug
   ```

---

## 🔐 Privacy & Security

UniBeacon prioritizes user privacy and data sovereignty:
- **Zero-Log Servers**: Relay servers handle packet routing strictly in RAM, eliminating persistent chat server records.
- **Data Ownership**: Chat history and user directory data reside exclusively inside the local SQLite database on your personal phone.

---

## 📄 License

This project is licensed under the [MIT License](LICENSE) (or applicable university/open-source license).
