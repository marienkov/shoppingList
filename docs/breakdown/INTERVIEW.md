# ShoppingList — Breakdown Log & Decisions

## Context & Foundations
- **Project Type**: Kotlin Multiplatform (Android & iOS) app using Compose Multiplatform for shared UI.
- **Specification Source**: `docs/Shopping List App – Specification v0.1.md` and `AGENTS.md`.
- **Existing Foundations**: Greenfield app with initial KMP module structure (`composeApp`), build scripts (`build.gradle.kts`, `settings.gradle.kts`), and cleaned up package name (`com.marvol.shoppinglist`).

## Architecture Decisions
1. **Target Platforms**: Android (`minSdk 29`, `targetSdk 37`) and iOS (`iosX64`, `iosArm64`, `iosSimulatorArm64`).
2. **Persistence Choice**: Room KMP (SQLite) for cross-platform data entities (`ShoppingList`, `ShoppingItem`, `Category`, `LearnedCategory`, `AppSettings`).
3. **Speech Recognition**: Native platform speech APIs (Android `SpeechRecognizer`, iOS `Speech` framework) behind common `expect`/`actual` `SpeechRecognizer` interface. Prefers local offline speech recognition with fallback to online recognition and status feedback.
4. **Offline HTML Exporter**: Self-contained static HTML checklist generator (`HtmlExporter`) with CSS variables, progressive enhancement JavaScript for ticking/localStorage, and a non-JS warning banner.
5. **Language Handling**: App UI locale follows system language (English fallback); dictation language is configured in Settings (Ukrainian or English). Category dictionary lookup searches both Ukrainian & English dictionaries simultaneously; learned category corrections are shared across languages.
6. **Category Ordering**: Fixed store-walk order (*Fruit & Vegetables* → *Bakery* → *Dairy* → *Meat & Fish* → *Household* → *Other*).
7. **Share Mechanism**: Native Share Sheet exporting `.html` file with short prefilled recommendation text.
8. **Dependency Injection**: Koin for Kotlin Multiplatform (`koin-core`, `koin-compose`, `koin-compose-viewmodel`).
