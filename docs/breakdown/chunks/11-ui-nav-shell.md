# Compose Multiplatform navigation shell & AppSettings integration

| | |
|---|---|
| ID | `ui-nav-shell` |
| Area | KMP UI & Presentation |
| Size | S |
| Wave | 3 |
| Status | Pending |
| Depends on | `ui-design-system`, `kmp-db` |
| Unlocks | `feature-my-lists`, `feature-settings` |

## Surface units
- none

## Goal
Set up Compose Multiplatform Navigation shell, edge-to-edge layout, and global `AppSettings` state loading.

## In scope
- Type-safe Compose Navigation routes (`MyListsRoute`, `ListEditorRoute(listId)`, `SettingsRoute`).
- `Scaffold` container with edge-to-edge safe area and IME keyboard padding support.
- Global `AppSettingsRepository` integration loading dictation language on startup.

## Out of scope
- Individual feature screen implementations (`feature-my-lists`, `feature-settings`, `feature-list-editor`).

## Builds on
- `ui-design-system` components and `kmp-db` repositories.

## Provides
- Navigation host and app scaffold wrapping all feature screens.

## Done when
- App launches into navigation shell, loads settings, and navigates between placeholder screens.

## Decisions from the breakdown
- Edge-to-edge layout respects safe area and keyboard insets across Android and iOS.

## Open questions for the deep-dive session
- iOS swipe-back gesture integration under Compose Navigation.
