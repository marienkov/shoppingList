# Domain models, category resolver, & key normalization

| | |
|---|---|
| ID | `domain-core` |
| Area | Domain Logic |
| Size | M |
| Wave | 1 |
| Status | Completed |
| Depends on | none |
| Unlocks | `domain-html-exporter`, `kmp-db` |

## Surface units
- none

## Goal
Implement pure Kotlin domain models (`ShoppingList`, `ShoppingItem`, `Category`, `LearnedCategory`, `AppSettings`) and `CategoryResolver` key normalization and prefix matching logic.

## In scope
- Domain data classes and value objects.
- Key normalization function: lowercasing, stripping digits, removing stop-words (units like kg/kilo/gr/g/lb, filler words like of/some).
- Bundled stem/prefix dictionary matching for English and Ukrainian.
- Category lookup order: 1) learned phrase override, 2) longest matching prefix in bundled dictionaries, 3) fallback "Other".
- Category store-walk fixed display ordering (*Fruit & Vegetables* → *Bakery* → *Dairy* → *Meat & Fish* → *Household* → *Other*).

## Out of scope
- Database persistence (`kmp-db`).
- HTML exporter string generation (`domain-html-exporter`).

## Builds on
- Pure Kotlin standard library in `commonMain`.

## Provides
- Core domain entities and `CategoryResolver` engine used by persistence, ViewModels, and HTML exporter.

## Done when
- Unit tests verify key normalization, longest-prefix matching across both languages, learned phrase overrides, and fallback behavior.

## Decisions from the breakdown
- Category lookup evaluates both English and Ukrainian dictionaries regardless of dictation language setting.
- Learned categories are shared globally across languages.

## Open questions for the deep-dive session
- Final stop-word dictionary list per language.
- Representation of default bundled dictionary JSON/resource files in `commonMain`.
