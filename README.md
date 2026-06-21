# 🏃 Fitness Tracker

A production-quality Android fitness tracker built from scratch with **Jetpack Compose** and **Clean Architecture**. It counts daily steps from the device's hardware sensor, logs workouts, and visualizes weekly progress — all backed by a fully reactive, offline-first data layer.

![Kotlin](https://img.shields.io/badge/Kotlin-2.0-7F52FF?logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4?logo=jetpackcompose&logoColor=white)
![Min SDK](https://img.shields.io/badge/Min%20SDK-26-3DDC84?logo=android&logoColor=white)
![Architecture](https://img.shields.io/badge/Architecture-Clean%20%2B%20MVVM-FF6F00)

---

## ✨ Features

- **Automatic step counting** via the `TYPE_STEP_COUNTER` hardware sensor, with per-day baseline tracking and device-reboot handling.
- **Workout logging** — type, duration, calories, notes, and date — with full create / edit / delete.
- **Animated Dashboard** — a `Canvas` step ring, daily stat tiles, and goal progress bars that update live.
- **Weekly Statistics** — a hand-built `Canvas` bar chart that's animated, tappable per day, and switchable between steps / calories / minutes.
- **Editable daily goals** (steps, calories, active minutes) that drive the Dashboard's targets.
- **History** grouped by date with per-type icons/colors, **swipe-to-delete with Undo**.
- **Athletic-orange Material 3 dark theme** with a consistent per-metric color language.

---

## 📸 Screenshots

> Screenshots live in the `/screenshots` folder.

| Dashboard | Workout Form | History | Statistics | Goals |
|---|---|---|---|---|
| ![Dashboard](screenshots/dashboard.jpg) | ![Workout Form](screenshots/workout-form.jpg) | ![History](screenshots/history.jpg) | ![Statistics](screenshots/statistics.jpg) | ![Goals](screenshots/goals.jpg) |

---

## 🛠 Tech Stack

| Layer | Technologies |
|-------|--------------|
| Language | Kotlin |
| UI | Jetpack Compose, Material 3, Navigation Compose |
| Architecture | Clean Architecture + MVVM |
| DI | Hilt |
| Persistence | Room |
| Async | Coroutines + Flow / StateFlow |
| Sensors | `SensorManager` (`TYPE_STEP_COUNTER`) |

---

## 🧱 Architecture

Strict Clean Architecture with the dependency rule pointing **inward** — the domain layer is pure Kotlin and depends on nothing.

```mermaid
graph TD
    subgraph Presentation
        A[Compose Screens] --> B[ViewModels / StateFlow]
    end
    subgraph Domain
        C[Use Cases] --> D[Repository Interfaces]
        E[Models]
    end
    subgraph Data
        F[Repository Impls] --> G[Room DAOs]
        F --> H[Step Sensor Source]
        I[Mappers]
    end
    B --> C
    F -. implements .-> D
```

- **Presentation** — Compose screens render immutable UI state exposed as `StateFlow`; ViewModels call use cases. No knowledge of Room or sensors.
- **Domain** — use cases, repository interfaces, and models. Pure Kotlin, fully unit-testable, no Android dependencies.
- **Data** — Room database, the sensor wrapper, repository implementations, and entity↔domain mappers. Implements the domain's interfaces; Hilt binds them at runtime.

Data flows reactively end-to-end: a change in Room or the sensor propagates through `Flow` → use case → ViewModel → recomposition, with no manual refresh logic.

---

## 📂 Project Structure

```
com.example.fitnesstracker
├── core
│   ├── ui/components/      # StatCard, GoalProgressBar, SectionHeader
│   ├── util/              # date helpers
│   └── navigation/        # routes + NavHost
├── data
│   ├── local/             # Room database, DAOs, entities
│   ├── sensor/            # StepSensorSource (SensorManager wrapper)
│   ├── mapper/            # entity ⇄ domain
│   └── repository/        # repository implementations
├── domain
│   ├── model/             # Workout, Goals, DailyStats, WeeklyStats…
│   ├── repository/        # repository interfaces
│   └── usecase/           # one responsibility each
├── di                     # Hilt modules (Database, Repository, Sensor)
└── presentation
    ├── dashboard/
    ├── workouts/
    ├── history/
    ├── statistics/
    └── goals/
```

---

## 🚀 Getting Started

### Prerequisites
- Android Studio (latest stable)
- JDK 11
- **A physical Android device** — emulators don't provide a real `TYPE_STEP_COUNTER` sensor, so step counting only works on hardware.
- Minimum SDK 26 (Android 8.0)

### Run
1. Clone the repo:
   ```bash
   git clone https://github.com/<your-username>/fitness-tracker.git
   ```
2. Open the project in Android Studio and let Gradle sync.
3. Run on a physical device.
4. Grant the **Physical activity** permission when prompted — step counting starts immediately.

---

## ⚠️ Known Limitations

- **Midnight rollover:** if the app is left open across midnight, the Dashboard shows the previous day until the screen is revisited. Step persistence is unaffected (each reading is dated correctly).
- **Sensor dependency:** step counting requires a device with a hardware step counter.
- **Local only:** data is stored on-device; there's no account or cloud sync.
- **Destructive migration:** the database uses `fallbackToDestructiveMigration` during development; real `Migration`s would be added before shipping updates.

---

## 🗺 Roadmap

- Real Room migrations
- Home-screen widget for daily steps
- Goal-reached notifications
- Background step tracking via a foreground service
- Light-theme refinement and dynamic-color option

---

## 👤 Author

**[Abdalsamee Alnajjar]** — [GitHub](https://github.com/Abdalsamee) · [LinkedIn](www.linkedin.com/in/abdalsamee-alnajjar)

