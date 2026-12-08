# Platform ShareSheet abstraction interface

| | |
|---|---|
| ID | `platform-share-interface` |
| Area | KMP Core & Persistence |
| Size | S |
| Wave | 1 |
| Status | Completed |
| Depends on | none |
| Unlocks | `android-share-impl`, `ios-share-impl` |

## Surface units
- none

## Goal
Define the common KMP `expect`/`actual` interface contract for opening the native OS share sheet to send local HTML files.

## In scope
- Common `ShareSheet` interface / `expect class` in `commonMain`.
- Sharing payload data class (file path/URI, mime type, title, recommendation message text).
- Stub/noop implementation for common testing.

## Out of scope
- Android `Intent` / `FileProvider` implementation (`android-share-impl`).
- iOS `UIActivityViewController` implementation (`ios-share-impl`).

## Builds on
- `commonMain` Kotlin source set.

## Provides
- `ShareSheet` abstraction consumed by List Editor ViewModel (`feature-list-editor`).

## Done when
- Interface compiles cleanly across `commonMain`, `androidMain`, and `iosMain` target declarations.

## Decisions from the breakdown
- Shared text sent with the file suggests opening the HTML checklist in a browser to tick items.

## Open questions for the deep-dive session
- Exact file sharing scope (file path string vs KMP File / URI wrapper).
