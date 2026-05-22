# ⚡ TaskFlow

TaskFlow is a sleek, modern, and high-performance task management Android application built with a native Kotlin architecture. Designed around clean UX principles, it offers an offline-first task tracking experience with fluid micro-animations, structured categorization, and robust persistence.

---

## ✨ Features

- **📂 Triple-Category Workflow**: Organize your focus dynamically across three distinct horizons:
  - 📌 **Today**: High-priority immediate tasks.
  - 🗓️ **Tomorrow**: Planned tasks for the next day.
  - ⏳ **Someday**: Long-term tasks or backlogged ideas.
- **⚡ Interactive Micro-Animations**: Smooth entry transitions, checklist check animations, and slide-out deletions that make managing your tasks feel incredibly responsive and alive.
- **📥 Bottom Quick-Add Bar**: Instant, friction-free task entry keyed to your active category with automatic soft keyboard management.
- **💾 Room Database Persistence**: Pure offline-first architecture with custom DAOs and livedata streams ensuring no task is ever lost.
- **🎨 Premium Visual Design**: Custom vector drawables, dynamic highlight state switching, and native system splash screens.

---

## 🏗️ Architecture & Design Pattern

TaskFlow follows the official Android **MVVM (Model-View-ViewModel)** architectural pattern combined with the **Repository Pattern** (managed through Room) to ensure clean separation of concerns, easy testing, and maintainability.

```mermaid
graph TD
    UI[MainActivity / ViewBinding] -->|Observes LiveData| VM[TaskViewModel]
    VM -->|Executes DB Ops| DAO[TaskDao]
    DAO -->|Reads/Writes| DB[(Room Database)]
    UI -->|User Interactions| VM
```

### 📁 Project Structure

```
TaskFlow/
│
├── app/
│   ├── src/main/java/com/taskflow/app/
│   │   ├── MainActivity.kt        # Main controller & entrance animations
│   │   ├── TaskFlowApp.kt         # Application class instantiating Room DB lazily
│   │   ├── data/                  # Data Layer (Room Entity, Database, DAO)
│   │   │   ├── Task.kt
│   │   │   ├── TaskCategory.kt
│   │   │   ├── TaskDao.kt
│   │   │   └── TaskDatabase.kt
│   │   └── ui/                    # UI Controllers & Adapter components
│   │       ├── CategoryAdapter.kt # Categories list with expand/collapse logic
│   │       ├── TaskAdapter.kt     # Item task checkboxes & slide-to-delete animation
│   │       └── TaskViewModel.kt   # LiveData holders & coroutine scope launchers
│   │
│   └── src/main/res/              # Design Resources (Layouts, Themes, Fonts, Drawables)
│       ├── layout/
│       │   ├── activity_main.xml
│       │   ├── dialog_add_task.xml
│       │   ├── item_category.xml
│       │   └── item_task.xml
│       └── values/
│           └── colors.xml          # Sleek tailored color palette
│
└── build.gradle.kts                # Core build configuration with Version Catalogs
```

---

## 🛠️ Tech Stack & Dependencies

- **Programming Language**: [Kotlin](https://kotlinlang.org/)
- **Local Database**: [Room Persistence Library](https://developer.android.com/training/data-storage/room) (SQLite wrapper)
- **Asynchronous Execution**: [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-overview.html)
- **Lifecycle Management**: [LiveData](https://developer.android.com/topic/libraries/architecture/livedata) & [ViewModel](https://developer.android.com/topic/libraries/architecture/viewmodel)
- **UI & Layouts**: ViewBinding, ConstraintLayout, RecyclerView
- **Design Tokens**: Material Design 3 (Google Fonts integration, custom drawables)
- **Splash Screen**: AndroidX Core Splashscreen API

---

## 🚀 Getting Started

### Prerequisites
- [Android Studio Koala](https://developer.android.com/studio) or newer.
- Android SDK 31 (Android 12) or newer (Target SDK is Android 15/16 - API 36).
- Gradle JDK Version 17.

### Installation & Run

1. **Clone the repository**:
   ```bash
   git clone https://github.com/samirkumar13/TaskFlow.git
   cd TaskFlow
   ```

2. **Open in Android Studio**:
   - Select **File > Open** and choose the `TaskFlow` directory.
   - Wait for Android Studio to sync the project with Gradle files.

3. **Run on an Emulator or Physical Device**:
   - Ensure an Android Virtual Device (AVD) is running or a physical device with USB debugging is connected.
   - Click the **Run (Play)** button in Android Studio.

---

## 📝 License

This project is open-source and available under the [MIT License](LICENSE).
