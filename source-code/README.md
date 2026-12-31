# DISCARD

## Application Name
**Discard** (DISCARD)

## Application ID
`com.discard.app` (configured in `app/build.gradle.kts`)

## Application Description
**Discard** is an offline-first Android mobile application built with Kotlin, Jetpack Compose, and Material 3 for disaster preparedness, interactive safety flashcards, preparation guides, offline search, and local disaster reporting. It does **not** display fake live emergency alerts and does **not** transmit reports automatically to government authorities.

## Target End Users
- Individuals and families building everyday emergency preparedness habits
- Students, commuters, and travelers who need quick offline safety flashcards
- Community volunteers and first-time emergency planners
- Users seeking an accessible, clutter-free disaster safety reference

## Application Features
- **Home Dashboard (`HomeScreen.kt`)**: Logo, welcome section, daily safety flashcard, disaster categories, preparedness shortcuts, Emergency Contacts & SOS Assistance quick actions, static emergency guidance, and search shortcut.
- **Disaster Categories (`DisasterGuidesData.kt`, `DisasterDetailScreen.kt`)**: 8 categories — Flood, Earthquake, Cyclone, Tsunami, Landslide, Wildfire, Drought, Industrial & Chemical Accidents — with definition, causes, warning signs, impacts, prevention, before/during/after instructions, **bookmark toggle with haptic feedback**, and **native Android sharing** (`Intent.ACTION_SEND`), sourced from **India's NDMA & NDRF, WHO, and the Red Cross**.
- **Interactive Flashcard System (`FlashcardsData.kt`, `InteractiveFlashcardsScreen.kt`)**: 16 offline flashcards (2 per category) with flip, next, previous, random, category filter, progress indicator, mark as learned, and learned-only review mode.
- **Safety Preparation Guides (`PreparationGuidesData.kt`, `SafetyPreparationGuidesScreen.kt`)**: 10 expandable guides (family planning, contacts, first-aid kit, food/water storage, documents, evacuation, go-bag, electrical safety, fire safety, personal safety).
- **Offline Search (`SearchContentScreen.kt`)**: Searches categories, flashcards, preparation guides, and emergency instructions with empty-query and no-match handling.
- **Local Disaster Reporting (`DisasterReportRepository.kt`, `DisasterReportsScreen.kt`)**: Device-only CRUD (save, view, edit, delete) with form validation, severity levels, user-entered location, date/time, and optional image attachment note/URI.
- **Safety Checklist & History (`HistoryScreen.kt`, `AddItemScreen.kt`)**: Track and resolve preparedness tasks with a clear-all action.
- **Settings (`SettingsScreen.kt`)**: Light/dark theme switch (hoisted in `MainActivity.kt`), preparedness reminders toggle, privacy notice, clear local data with confirmation dialog, and app metadata.
- **Reusable UI Components (`ui/components/`)**: `AppHeader`, `DiscardBottomBar`, `DisasterCategoryCard`, `FlashcardCard`, `SafetyInstructionCard`, `EmergencyWarningBanner`, `DiscardButtons`, `LoadingState`, and `EmptyState`.

## Technology Stack
- **Language**: Kotlin `2.0.21`
- **UI**: Jetpack Compose + Material 3 (Compose BOM `2024.12.01`)
- **Navigation**: Jetpack Navigation Compose `2.8.5`
- **Build System**: Android Gradle Plugin `8.7.3`, Gradle Version Catalog (`gradle/libs.versions.toml`)
- **SDK Targets**: `minSdk = 24`, `compileSdk = 35`, `targetSdk = 35`
- **Testing**: JUnit `4.13.2`, `kotlinx-coroutines-test` `1.9.0`

## Project Architecture
MVVM + unidirectional data flow (`source-code/app/src/main/java/com/discard/app/`):
- `model/` — Immutable data models (`DiscardItem`, `DisasterGuide`, `SafetyFlashcard`, `PreparationGuide`, `DisasterReport`).
- `data/` — Offline data sources and repositories (`DiscardRepository`, `DisasterReportRepository`, `DisasterGuidesData`, `FlashcardsData`, `PreparationGuidesData`).
- `di/` — Lightweight `AppContainer` attached to `DiscardApplication`.
- `viewmodel/` — `DiscardViewModel` exposing `StateFlow<DiscardUiState>`.
- `ui/theme/` — Material 3 palette (`DeepNavy` `#10243A`, `DarkNavyBackground` `#0B1420`, `EmergencyRed` `#D9363E`, `SafetyOrange` `#F28C28`, `Teal` `#168C88`, `SafetyGreen` `#2E9D68`, `LightBackground` `#F4F7FA`, light & dark schemes) and typography.
- `ui/components/` — Reusable UI building blocks.
- `ui/navigation/` — `DiscardRoute` sealed routes and `DiscardNavHost`.
- `ui/screens/` — Feature screens.

## Technical Workflow
1. `MainActivity` initializes `DiscardTheme` (with user-toggleable dark/light state) and `DiscardViewModel` from `DiscardApplication.container`.
2. `DiscardNavHost` renders the bottom navigation bar (`Home`, `Learn`, `Cards`, `Checklist`, `Settings`) and handles transitions to secondary routes (`disaster_detail/{disasterId}`, `guides`, `emergency_instructions`, `search`, `reports`, `add_item`).
3. Screens observe immutable state flows and dispatch user events directly back to ViewModels or local state holders.

## Database Structure
- Currently uses clean, offline-ready in-memory `StateFlow` repositories (`InMemoryDiscardRepository` and `LocalDisasterReportRepository`) structured behind interfaces so Room DAOs can be plugged in without modifying UI screens.
- Core entity fields:
  - `DiscardItem`: `id`, `title`, `note`, `category`, `decision`, `createdAtMillis`
  - `DisasterReport`: `id`, `category`, `description`, `location`, `dateTime`, `severity`, `imageAttachmentNote`

## Installation Instructions
1. Clone the repository: `git clone https://github.com/thilakavathi-123/mock_app_2.git`
2. Open the `source-code/` folder in **Android Studio** (Ladybug or newer recommended).
3. Allow Android Studio to sync Gradle dependencies and generate/attach a local Gradle wrapper if not present.

## Build Instructions
From `source-code/` (once Gradle wrapper / Android SDK is configured):
- Debug APK: `./gradlew assembleDebug`
- Unit tests: `./gradlew test`
- Release APK: Not configured (no signing keystore committed).

## Testing Information
- Unit tests are located at `source-code/app/src/test/java/com/discard/app/DiscardViewModelTest.kt`, covering queue insertion, decision updates, and clearing resolved items.

## APK Generation Information
- Debug APK output path when built with Gradle: `source-code/app/build/outputs/apk/debug/app-debug.apk`.
- No debug or release APK has been generated in this environment because Gradle build execution was not completed here.

## Privacy and Permissions Information
- No dangerous runtime permissions (`ACCESS_FINE_LOCATION`, `CAMERA`, `INTERNET`) are requested in `AndroidManifest.xml`.
- Disaster reports stay strictly **local to the device** and are never automatically transmitted to government authorities.
- No API keys, passwords, or signing credentials are committed to the repository.

## GitHub Repository Information
- **Repository URL**: `https://github.com/thilakavathi-123/mock_app_2.git`
- **Branch**: `main`
- **Project Directory**: `source-code/`
