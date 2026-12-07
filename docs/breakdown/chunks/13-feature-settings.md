# Settings screen & dictionary reset

| | |
|---|---|
| ID | `feature-settings` |
| Area | KMP UI & Presentation |
| Size | S |
| Wave | 4 |
| Status | Pending |
| Depends on | `ui-nav-shell` |
| Unlocks | none |

## Surface units
- Settings Screen (`Settings.png`)

## Goal
Implement the Settings screen for dictation language selection (Ukrainian/English) and resetting learned category overrides.

## In scope
- `SettingsViewModel` managing dictation language state and learned categories count.
- UI layout for dictation language selection (Ukrainian / English).
- "Reset Learned Categories" button with confirmation dialog clearing `LearnedCategory` database table.

## Out of scope
- Voice input engine (`platform-speech-interface`, `android-speech-impl`, `ios-speech-impl`).

## Builds on
- `ui-nav-shell` and `kmp-db` repositories.

## Provides
- Settings screen composable and preference updates.

## Done when
- UI integration tests verify dictation language switching and learned categories reset confirmation.

## Decisions from the breakdown
- App interface language follows system locale (English fallback); dictation language is a separate setting in Settings.

## Open questions for the deep-dive session
- Displaying count of learned category items on the Reset row.
