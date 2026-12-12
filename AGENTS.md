# Shopping List App – Project Overview & Agent Guide

## 1. Executive Summary
A local-first Kotlin Multiplatform (Android & iOS) shopping list app built with Compose Multiplatform.
- **Specification**: Initial product specification is documented in [shopping-list-app-specification-v0.1.md](docs/shopping-list-app-specification-v0.1.md) (living draft, subject to change as requirements evolve).
- **Core Concept**: Voice-driven list creation (hold-to-talk) with automatic category assignment, exported as a single self-contained offline HTML checklist shared via instant messengers.
- **No Backend & No Accounts**: 100% offline; state is persisted locally on device using Room KMP.
- **Target Audience**: Households (e.g. couples/families).
- **Supported Dictation Languages**: Ukrainian and English.

## 2. Tech Stack & Target Platforms
- **UI Framework**: Compose Multiplatform (shared UI across Android & iOS)
- **Core Architecture**: Shared Domain, Data, Presentation (ViewModel), and UI layers in KMP
- **Target Platforms**: 
  - Android (`minSdk 29`, `targetSdk 37`, namespace `com.marvol.shoppinglist`)
  - iOS (`iosX64`, `iosArm64`, `iosSimulatorArm64`)
- **Persistence**: Room KMP (SQLite)
- **Dependency Injection**: Koin (KMP Koin Core, Koin Compose, Koin ViewModel)
- **Speech Recognition**: Platform-native speech APIs (Android `SpeechRecognizer`, iOS `Speech` framework) via `expect`/`actual` interfaces.
- **Sharing**: Native OS Share Sheet exporting self-contained HTML files with custom share text.

## 3. Screens & Wireframes (`ui/` folder)
The target UI flows, screen descriptions, and wireframe PNG references are documented in [ui/README.md](ui/README.md).

## 4. Decided Architectural & Project Decisions
- **Database**: Room KMP (SQLite).
- **Dependency Injection**: Koin for KMP (constructor-reference bindings like `singleOf`, `viewModelOf`, initialized via `initKoin` in `commonMain` and called once per platform at app startup).
- **Interface vs. Dictation Language**: App UI language follows system locale (English fallback); dictation language is configured separately in Settings. Dictionary prefix matching searches both Ukrainian and English dictionaries regardless of dictation setting.
- **Sharing Text**: Share Sheet attaches a short message recommending opening the HTML file in a browser.
- **Package Naming**: Cleaned up to `com.marvol.shoppinglist` / root project `ShoppingList`.

## 5. Agent Workflow Rules & Skills
- **Git Staging**: Whenever a new file is created, immediately stage it with `git add <file-path>` (or `git add .`) so that newly created files are tracked in Git.
- **Project Breakdown**: The project was already broken down into dependency-ordered work chunks using the `project-breakdown` skill. The project breakdown structure, overview, and chunk specifications are stored in `docs/breakdown/` (including `OVERVIEW.md`, `chunks/`, `graph.html`, and `graph.json`).
- **OpenSpec Skill**: We use OpenSpec (`openspec-*` skills) in this project to propose, spec out, explore, update, and apply feature changes. Specifications and active/archived change sets are managed in `openspec/` (`openspec/specs/` and `openspec/changes/`).

## 6. Open Tasks & Testing Risks
1. **iOS HTML Checklist Testing**: Verify HTML file handling & `localStorage` when opened via WhatsApp, Mail, and Files on a physical iPhone.
2. **Offline Speech Recognition Verification**: Test Ukrainian offline speech recognition on real Android & iOS devices.
3. **Stop-word Dictionary**: Finalize the list of unit and filler words for Ukrainian and English.
4. **iOS UI Native Feel**: Ensure swipe-back gestures and keyboard insets feel native under Compose Multiplatform on iOS.
