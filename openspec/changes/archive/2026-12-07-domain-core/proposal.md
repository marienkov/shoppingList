# Proposal

## Why

Establish the foundational pure Kotlin domain models (`ShoppingList`, `ShoppingItem`, `Category`, `LearnedCategory`, `AppSettings`), language configuration (`DictationLanguage`), key normalization pipeline, and `CategoryResolver` engine. This chunk forms the core domain layer required by persistence, HTML exporter, and presentation layers without depending on platform or UI frameworks.

## What Changes

- Create domain data classes and value objects (`ShoppingList`, `ShoppingItem`, `Category`, `LearnedCategory`, `AppSettings`) using `String` UUID identifiers.
- Create `DictationLanguage` enum (`UKRAINIAN`, `ENGLISH`) supporting ISO language codes (`"uk"`, `"en"`).
- Implement string key normalization logic that lowercases input text, strips numbers and punctuation (preserving Ukrainian apostrophes `'`), removes stop-words (units like kg, kilo, g, л, грн, etc., and filler words like of, some, купити), and trims whitespace.
- Implement `CategoryResolver` with bundled stem/prefix dictionaries for English and Ukrainian.
- Implement category lookup order:
  1. Exact match on user-defined `LearnedCategory` overrides.
  2. Longest matching prefix across bundled English & Ukrainian dictionaries.
  3. Fallback to `"Other"` category.
- Implement fixed store-walk display ordering for categories (*Fruit & Vegetables* → *Bakery* → *Dairy* → *Meat & Fish* → *Household* → *Other*).
- Add comprehensive Kotlin unit tests in `commonTest` for normalization, dictionary matching, learned phrase overrides, and store-walk category sorting.

## Capabilities

### New Capabilities

- `domain/core`: Pure domain entities, key normalization, category resolution engine, and dictation language settings.

### Modified Capabilities

(None)

## Impact

- Creates domain code under `composeApp/src/commonMain/kotlin/com/marvol/shoppinglist/domain/`.
- Unlocks future data layer (`kmp-db`) and HTML exporter (`domain-html-exporter`).
- No breaking changes; pure addition of domain logic to `commonMain`.
