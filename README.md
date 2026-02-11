# Pixelated Time

A customizable Wear OS smartwatch clock app featuring 10 unique clock faces and 14 typography options, built with Kotlin and Jetpack Compose.

## Features

- **10 Clock Face Styles**
  - *Analog:* Classic, Minimal, Roman, Dots, Indices
  - *Digital:* Standard, Binary, Blocks, Seven-Segment, Word
- **14 Font Options** from the Geist family
  - 9 Geist Mono weights (Thin through UltraBlack)
  - 5 Geist Pixel variants (Square, Grid, Circle, Triangle, Line)
- **Persistent Preferences** — your clock face and font choices are saved across sessions
- **Long-press Settings** — long-press the watch face to switch styles

## Tech Stack

- **Language:** Kotlin 2.1.0
- **UI:** Jetpack Compose with Wear OS Compose Material 3
- **Storage:** AndroidX DataStore Preferences
- **Min SDK:** 30 (Android 11) / **Target SDK:** 36

## Project Structure

```
app/src/main/java/com/pixelatedtime/app/
├── data/
│   ├── model/
│   │   ├── ClockFaceType.kt       # 10 clock face types (analog + digital)
│   │   └── FontChoice.kt          # 14 font options (mono + pixel)
│   └── preferences/
│       └── UserPreferences.kt     # DataStore-backed persistent settings
└── ui/
    ├── MainActivity.kt            # App entry point
    ├── WatchScreen.kt             # Main clock display
    ├── clockface/
    │   ├── ClockFaceRenderer.kt   # Routes to the selected clock face
    │   ├── ClockState.kt          # Real-time state (100ms tick)
    │   ├── analog/                # 5 analog clock implementations
    │   └── digital/               # 5 digital clock implementations
    ├── settings/
    │   └── SettingsScreen.kt      # Clock face & font picker
    └── theme/
        ├── Color.kt               # Color palette
        ├── Theme.kt               # Compose theme setup
        └── FontProvider.kt        # Font loading & mapping
```

## Building

Requires JDK 17 and the Android SDK (compile SDK 36).

```bash
# Debug build
./gradlew assembleDebug

# Install on a connected Wear OS device or emulator
./gradlew installDebug
```

## License

[MIT](LICENSE) — Copyright (c) 2026 Dennis Myshkovskiy
