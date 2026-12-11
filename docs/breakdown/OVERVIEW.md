# ShoppingList — Project Breakdown

> Initial plan created with Project Breakdown. This is starting context for chunk sessions, not a living spec. Each chunk session produces its own detailed implementation spec.

## Current Project Status
- **Overall Progress**: 5 / 14 Chunks Completed (36% complete)
- **Completed Chunks**:
  - `01-domain-core`: Domain models (`ShoppingList`, `ShoppingItem`, `Category`, `LearnedCategory`, `AppSettings`, `DictationLanguage`), `KeyNormalizer`, `CategoryResolver` with stem/prefix matching dictionaries for EN & UA, `DomainModule` Koin DI, and unit tests (`KeyNormalizerTest`, `CategoryResolverTest`).
  - `02-platform-share-interface`: `SharePayload` model, `ShareSheet` interface, `FakeShareSheet` stub, `FakeShareSheetTest` unit tests, and `PlatformShareModule` Koin DI.
  - `03-platform-speech-interface`: `SpeechRecognizer` interface, `SpeechEvent` / `SpeechError` hierarchy, `FakeSpeechRecognizer` stub, `FakeSpeechRecognizerTest` unit tests, and `PlatformSpeechModule` Koin DI.
  - `04-ui-design-system`: Compose Multiplatform Material 3 theme (`Theme.kt`, `Color.kt`, `Type.kt`, `Dimens.kt`) and design system components (`TouchTargetRow`, `CategoryHeaderPill`, `ShoppingListDialog`, `UndoSnackbarBanner`, `HoldToTalkMicButton`, `DesignSystemShowcase`).
  - `07-android-share-impl`: `AndroidShareSheet` implementation using `FileProvider` & `Intent.ACTION_SEND` chooser, `file_paths.xml` config, `androidx.core:core-splashscreen` setup, and `PlatformShareModule` Koin binding in `androidMain`.
- **In Progress / Next Up**:
  - `05-domain-html-exporter` & `06-kmp-db` (Wave 2 domain/data layers)

## Vision
A local-first Kotlin Multiplatform app for Android and iOS built with Compose Multiplatform. Users create shopping lists by voice (hold-to-talk mic button, one item per press) or text, automatically categorized by a stem-matching dictionary (English & Ukrainian) with self-improving learned categories, and export lists as self-contained offline HTML checklists for sharing via messaging apps. No backend, no accounts, 100% offline.

## Scope of the first version
**In:**
- Voice dictation (hold-to-talk mic button, 1 item per press, ~0.5s audio tail buffer).
- Manual text typing alternative & item editing (text & category).
- Category resolver (stem/prefix matching for English & Ukrainian, learned category overrides, default "Other").
- Store-walk category display order & item drag-reordering within category.
- My Lists screen (named lists, edit in-place, swipe/long-press delete with 5s Undo snackbar).
- Settings screen (dictation language UA/EN, reset learned categories).
- Platform splash screen (SplashScreen API on Android, LaunchScreen on iOS).
- Native share sheet integration exporting single-file offline HTML checklist with progress bar, strike-through, `localStorage` persistence, and non-JS fallback header.

**Out:**
- Backend server, accounts, Firebase, cloud sync.
- Sender seeing recipient's ticks in real time.
- Quantity parsing, unit normalization, duplicate merging.
- Dragging items across categories or reordering categories themselves.
- Continuous dictation, remote speech recognition (Vosk/Whisper), or on-device LLM parsing.

## Tech stack
| Area | Choice | Why (main reason) | Alternatives considered |
|---|---|---|---|
| Domain Logic | Kotlin Common (`commonMain`) | Pure Kotlin, 100% testable without platform dependencies | Platform-specific domain logic |
| KMP Core & Persistence | Room KMP + Coroutines/Flow | Direct Flow integration, compile-time query safety, official KMP support | SQLDelight |
| KMP UI | Compose Multiplatform | Single shared UI codebase for Android and iOS | Native Jetpack Compose + SwiftUI |
| Speech Recognition | Android `SpeechRecognizer` / iOS `Speech` framework | Native platform APIs, local offline support, zero third-party dependencies | Vosk, Whisper, Cloud Speech API |
| Sharing | Native Share Sheet (`Intent.ACTION_SEND` / `UIActivityViewController`) | Native platform UX, simple file attachment export | Web server link sharing |

## Areas
| Area | What it covers | Chunks |
|---|---|---|
| `domain` | Core business logic, key normalization, category dictionary matching, and HTML export generation | `01-domain-core`, `05-domain-html-exporter` |
| `kmp-core` | Shared database, platform abstraction interfaces (speech, share sheet) | `02-platform-share-interface`, `03-platform-speech-interface`, `06-kmp-db` |
| `kmp-ui` | Shared Compose Multiplatform UI, design system, navigation shell, and screen ViewModels | `04-ui-design-system`, `11-ui-nav-shell`, `12-feature-my-lists`, `13-feature-settings`, `14-feature-list-editor` |
| `android` | Android platform implementations (SpeechRecognizer, ShareSheet, SplashScreen) | `07-android-share-impl`, `08-android-speech-impl` |
| `ios` | iOS platform implementations (SFSpeechRecognizer, UIActivityViewController, LaunchScreen) | `09-ios-share-impl`, `10-ios-speech-impl` |

## Surface inventory
| Area | Unit | Built by chunk |
|---|---|---|
| `android` / `ios` | Splash Screen | `07-android-share-impl`, `09-ios-share-impl` |
| `kmp-ui` | My Lists Screen | `12-feature-my-lists` |
| `kmp-ui` | Empty State Screen | `14-feature-list-editor` |
| `kmp-ui` | List Editor Screen & Hold-to-Talk Mic | `14-feature-list-editor` |
| `kmp-ui` | Mic Permission Denied Banner | `14-feature-list-editor` |
| `kmp-ui` | Settings Screen | `13-feature-settings` |
| `domain` | Offline HTML Checklist Page | `05-domain-html-exporter` |

## Existing foundations
- KMP Gradle project structure with `:composeApp` module configured for Android and iOS.
- Cleaned up package namespace (`com.marvol.shoppinglist`).
- Top-level wireframes (`./ui/`) and specification documents (`AGENTS.md`, `docs/Shopping List App – Specification v0.1.md`).

## Structural approach
- Shared domain logic (`domain-core`) settled in Wave 1 before persistence, UI, or export generator build on it.
- Speech recognition and Share Sheet APIs defined as shared `expect`/`actual` interfaces in Wave 1 (`platform-speech-interface`, `platform-share-interface`).
- Platform-specific implementations (`android-*`, `ios-*`) built in parallel in Wave 2.
- UI builds on Design System (`ui-design-system`), Navigation Shell (`ui-nav-shell`), and Feature Screens (`feature-my-lists`, `feature-settings`, `feature-list-editor`).

## Waves
| Wave | Chunks (parallelizable) |
|---|---|
| 1 | `domain-core` (Domain, M - **COMPLETED**), `platform-share-interface` (KMP Core, S - **COMPLETED**), `platform-speech-interface` (KMP Core, S - **COMPLETED**), `ui-design-system` (KMP UI, M - **COMPLETED**) |
| 2 | `domain-html-exporter` (Domain, S), `kmp-db` (KMP Core, M), `android-share-impl` (Android, S - **COMPLETED**), `android-speech-impl` (Android, M), `ios-share-impl` (iOS, S), `ios-speech-impl` (iOS, M) |
| 3 | `ui-nav-shell` (KMP UI, S) |
| 4 | `feature-my-lists` (KMP UI, M), `feature-settings` (KMP UI, S) |
| 5 | `feature-list-editor` (KMP UI, L) |

**Critical path:** `domain-core` → `kmp-db` → `ui-nav-shell` → `feature-my-lists` → `feature-list-editor`

## Chunk index
| # | Chunk | Area | Size | Wave | Status | Depends on | Unlocks |
|---|---|---|---|---|---|---|---|
| 01 | [Domain models, category resolver, & key normalization](chunks/01-domain-core.md) | Domain | M | 1 | **Completed** | — | `domain-html-exporter`, `kmp-db` |
| 02 | [Platform ShareSheet abstraction interface](chunks/02-platform-share-interface.md) | KMP Core | S | 1 | **Completed** | — | `android-share-impl`, `ios-share-impl` |
| 03 | [Platform SpeechRecognizer abstraction interface](chunks/03-platform-speech-interface.md) | KMP Core | S | 1 | **Completed** | — | `android-speech-impl`, `ios-speech-impl` |
| 04 | [Compose Multiplatform design system & theme](chunks/04-ui-design-system.md) | KMP UI | M | 1 | **Completed** | — | `ui-nav-shell` |
| 05 | [Offline HTML checklist generator](chunks/05-domain-html-exporter.md) | Domain | S | 2 | Pending | `domain-core` | `feature-list-editor` |
| 06 | [Room KMP database & DAOs](chunks/06-kmp-db.md) | KMP Core | M | 2 | Pending | `domain-core` | `ui-nav-shell` |
| 07 | [Android ShareSheet & launch screen implementation](chunks/07-android-share-impl.md) | Android | S | 2 | **Completed** | `platform-share-interface` | — |
| 08 | [Android SpeechRecognizer platform implementation](chunks/08-android-speech-impl.md) | Android | M | 2 | Pending | `platform-speech-interface` | — |
| 09 | [iOS ShareSheet & launch screen implementation](chunks/09-ios-share-impl.md) | iOS | S | 2 | Pending | `platform-share-interface` | — |
| 10 | [iOS Speech framework platform implementation](chunks/10-ios-speech-impl.md) | iOS | M | 2 | Pending | `platform-speech-interface` | — |
| 11 | [Compose Multiplatform navigation shell & AppSettings integration](chunks/11-ui-nav-shell.md) | KMP UI | S | 3 | Pending | `ui-design-system`, `kmp-db` | `feature-my-lists`, `feature-settings` |
| 12 | [My Lists screen & list management](chunks/12-feature-my-lists.md) | KMP UI | M | 4 | Pending | `ui-nav-shell` | `feature-list-editor` |
| 13 | [Settings screen & dictionary reset](chunks/13-feature-settings.md) | KMP UI | S | 4 | Pending | `ui-nav-shell` | — |
| 14 | [List Editor screen & voice hold-to-talk integration](chunks/14-feature-list-editor.md) | KMP UI | L | 5 | Pending | `feature-my-lists`, `domain-html-exporter`, `platform-speech-interface`, `platform-share-interface` | — |

## Global open questions
- Finalization of the bundled stem/prefix stop-words dictionaries for Ukrainian and English.
- Real-device verification of iOS local file opening via WhatsApp/Files webview.

## Viewing the graph
Open `graph.html` in a browser. Regenerate after editing `graph.json`:
`python3 .agents/skills/project-breakdown/scripts/build_graph.py docs/breakdown/graph.json`

## Starting a chunk session
Use this prompt to begin work on a chunk in a fresh session:

    We're starting chunk `<id>` from docs/breakdown/chunks/<NN-id>.md.
    Read docs/breakdown/OVERVIEW.md for the project context and that chunk file
    for scope, dependencies and open questions. Check that every chunk it depends
    on is complete, and read what they provide. Then interview me about the open
    questions and edge cases for this chunk before planning the implementation.
    Stay within the chunk's scope; anything outside it belongs to another chunk.
