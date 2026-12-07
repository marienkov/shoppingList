# Shopping List App – Project Overview & Agent Guide

## 1. Executive Summary
A local-first Kotlin Multiplatform (Android & iOS) shopping list app built with Compose Multiplatform.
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
The wireframe PNGs located in `./ui/` define the target UI flows and design language:
1. **Splash screen** (`Splash screen.png`): Platform launch mechanisms (SplashScreen API / launch screen) using app icon & theme.
2. **My lists** (`My lists.png`): Overview of saved lists (name, item count, last edited date), "+ New list" action, edit in place, swipe/long-press delete with 5-second Undo snackbar.
3. **Empty state** (`Empty state.png`): Guidance screen when a list editor has no items.
4. **List editor** (`List editor.png`): Category-grouped items, manual text input field, and prominent 64dp hold-to-talk mic button.
5. **Item deleted – Undo** (`Item deleted – Undo.png`): 5-second Undo snackbar banner.
6. **Microphone permission denied** (`Microphone permission denied.png`): Graceful permission dialog directing to Settings, keeping manual typing available.
7. **Settings** (`Settings.png`): Dictation language selector (Ukrainian / English) & "Reset Learned Categories" action.
8. **Recipient page (HTML file)** (`Recipient page (HTML file).png`): Single-file offline HTML checklist with progress bar, category grouping, strike-through items, and `localStorage` state persistence.
9. **Design tokens** (`Design tokens.png`): Complete token design reference.

## 4. Key Architectural Components & Domain Rules

### 4.1 Voice Input (`SpeechRecognizer`)
- **Interface**: `SpeechRecognizer.listen(language): Flow<SpeechEvent>` emitting `Partial`, `Utterance`, and `Error` events.
- **Hold-to-talk mic button**: Adds one item per press; keeps listening for an additional ~0.5s audio tail buffer after release to prevent cutting off the last word.
- **Speech Recognition Fallback**: Prefers local offline speech recognition. If unavailable on device, falls back to online recognition, showing a clear message when offline without a downloaded language pack.

### 4.2 Category Matching Engine (`CategoryResolver`)
- **Normalization Key**: Lowercase string with digits and stop-words (units like `kg`, `kilo`, `gr`, `g`, `lb`, and filler words like `some`, `of`, etc.) stripped out. Original text is preserved for display.
- **Lookup Order**:
  1. `LearnedCategory` match (saved user correction for the phrase key).
  2. Bundled dictionary stem/prefix match (longest matching prefix wins across both English & Ukrainian dictionaries).
  3. Default fallback: `"Other"` category.
- **Category Customization**: Changing an item's category saves a `LearnedCategory` entry under its matching key. Learned categories are shared across languages.
- **Category Display Order**: Fixed store-walk order: *Fruit & Vegetables* → *Bakery* → *Dairy* → *Meat & Fish* → *Household* → *Other*.
- **Item Reordering**: Drag-and-drop within the same category only.

### 4.3 HTML Exporter (`HtmlExporter`)
- Generates a standalone, zero-dependency HTML checklist file named `<List name> – shared <date>.html`.
- **Progressive Enhancement**: Static HTML markup renders the full list even if JavaScript is disabled/unsupported; JavaScript adds interactive ticking and `localStorage` persistence under a per-export ID.
- Displays a visible fallback banner at the top telling recipients to open in a browser if JavaScript is not executed by the webview.

### 4.4 Data Entities (Room KMP)
- `ShoppingList`: `id`, `name`, `createdAt`, `updatedAt`
- `ShoppingItem`: `id`, `listId`, `text`, `categoryId`, `position`, `createdAt`
- `Category`: `id`, `displayName` (per language), `sortOrder`
- `LearnedCategory`: `matchKey`, `categoryId`, `updatedAt`
- `AppSettings`: `dictationLanguage`

## 5. UI Requirements & Design Tokens
- **Touch Targets**: Minimum 48dp (row heights 48–52dp, mic button 64dp).
- **Edge-to-Edge**: Bottom bar adjusts dynamically above IME/keyboard insets.
- **Theming**: Supports system light and dark themes.
- **Colors**:
  - `bg`: `#fbfaf7` | `surface`: `#ffffff` | `surface-alt`: `#eef3ef`
  - `text`: `#1d2420` | `text-muted`: `#5f6a64` | `line`: `#e2e0d8`
  - `accent`: `#2f6b4f` | `on-accent`: `#ffffff` | `new-highlight`: `#e6f1ea` | `danger`: `#a23b2a`
- **Typography**: Display 28/700, Title 22/700, Subtitle 20/600, Card Title 18/600, Body 17/400, Secondary 14/400, Overline 13/600 caps, Caption 12/400.
- **Corner Radii**: Cards 14dp, Pills 24–28dp, Dialogs 28dp.

## 6. Decided Architectural & Project Decisions
- **Database**: Room KMP (SQLite).
- **Dependency Injection**: Koin for KMP (constructor-reference bindings like `singleOf`, `viewModelOf`, initialized via `initKoin` in `commonMain` and called once per platform at app startup).
- **Interface vs. Dictation Language**: App UI language follows system locale (English fallback); dictation language is configured separately in Settings. Dictionary prefix matching searches both Ukrainian and English dictionaries regardless of dictation setting.
- **Sharing Text**: Share Sheet attaches a short message recommending opening the HTML file in a browser.
- **Package Naming**: Cleaned up to `com.marvol.shoppinglist` / root project `ShoppingList`.

## 7. Agent Workflow Rules
- **Git Staging**: Whenever a new file is created, immediately stage it with `git add <file-path>` (or `git add .`) so that newly created files are tracked in Git.

## 8. Open Tasks & Testing Risks
1. **iOS HTML Checklist Testing**: Verify HTML file handling & `localStorage` when opened via WhatsApp, Mail, and Files on a physical iPhone.
2. **Offline Speech Recognition Verification**: Test Ukrainian offline speech recognition on real Android & iOS devices.
3. **Stop-word Dictionary**: Finalize the list of unit and filler words for Ukrainian and English.
4. **iOS UI Native Feel**: Ensure swipe-back gestures and keyboard insets feel native under Compose Multiplatform on iOS.
