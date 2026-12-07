# Room KMP database & DAOs

| | |
|---|---|
| ID | `kmp-db` |
| Area | KMP Core & Persistence |
| Size | M |
| Wave | 2 |
| Status | Pending |
| Depends on | `domain-core` (Domain models) |
| Unlocks | `ui-nav-shell` |

## Surface units
- none

## Goal
Implement local SQLite database persistence using Room KMP for Android and iOS targets.

## In scope
- Room entities: `ShoppingListEntity`, `ShoppingItemEntity`, `CategoryEntity`, `LearnedCategoryEntity`, `AppSettingsEntity`.
- Room DAOs with reactive Kotlin `Flow` queries and suspend CRUD operations.
- Database builder configuration for Android (`Context`) and iOS (`NSHomeDirectory`).
- Mappers converting Room entities to `domain-core` models.

## Out of scope
- UI ViewModels (`feature-*`).

## Builds on
- `androidx.room` KMP library and `domain-core` models.

## Provides
- `ShoppingDatabase` and repository implementations consumed by `ui-nav-shell` and feature screens.

## Done when
- In-memory Room KMP integration tests pass on Android and iOS for CRUD operations and reactive Flow updates.

## Decisions from the breakdown
- Persistence library is Room KMP.

## Open questions for the deep-dive session
- Room database migration strategy for future schema changes.
