# Design

## Context

This document outlines the design for the core domain layer of the Shopping List KMP app. See `proposal.md` for background and `specs/domain/core/spec.md` for requirements.

The code will be placed in `composeApp/src/commonMain/kotlin/com/marvol/shoppinglist/domain/` with zero third-party framework dependencies.

## Goals / Non-Goals

**Goals:**
- Provide clean Kotlin data classes and enums representing core domain entities.
- Implement string key normalization to strip quantities, units, filler words, digits, and unnecessary punctuation.
- Implement a fast `CategoryResolver` supporting learned overrides, prefix dictionary matching (Ukrainian + English), and store-walk category sorting.
- Provide unit tests in `commonTest` covering normalization and resolution.

**Non-Goals:**
- Database persistence (Room KMP) or DAOs (`kmp-db` chunk).
- Offline HTML generation (`domain-html-exporter` chunk).
- UI composables, ViewModels, or platform speech recognition APIs.

## Architecture & Data Models

### Class Breakdown

1. **Entities & Value Objects** (`domain/model/`)
   - `ShoppingList`: `id: String`, `name: String`, `createdAt: Long`, `updatedAt: Long`
   - `ShoppingItem`: `id: String`, `listId: String`, `text: String`, `categoryId: String`, `position: Int`, `isCompleted: Boolean`, `createdAt: Long`
   - `Category`: `id: String`, `sortOrder: Int`
   - `LearnedCategory`: `matchKey: String`, `categoryId: String`, `updatedAt: Long`
   - `AppSettings`: `dictationLanguage: DictationLanguage`
   - `DictationLanguage`: Enum with `UKRAINIAN("uk")`, `ENGLISH("en")`

2. **Predefined Categories**
   - Store-walk ordered list:
     1. `fruit_veg` (Fruit & Vegetables / Фрукти та овочі, sortOrder = 1)
     2. `bakery` (Bakery / Випічка та хліб, sortOrder = 2)
     3. `dairy` (Dairy / Молочні продукти, sortOrder = 3)
     4. `meat_fish` (Meat & Fish / М'ясо та риба, sortOrder = 4)
     5. `household` (Household / Товари для дому, sortOrder = 5)
     6. `other` (Other / Інше, sortOrder = 6)

3. **Key Normalization Engine** (`domain/engine/KeyNormalizer.kt`)
   - Function `normalize(text: String): String`
   - Steps:
     1. Lowercase text.
     2. Replace digits, symbols, and non-letter punctuation with space, keeping letters and Ukrainian apostrophe (`'`).
     3. Tokenize by whitespace.
     4. Filter out unit stop-words (`kg`, `kilo`, `g`, `gram`, `lb`, `oz`, `l`, `liter`, `кг`, `кіло`, `г`, `грам`, `л`, `літр`, `пачка`, `пляшка`, `упаковка`, `штук`, etc.) and filler stop-words (`some`, `of`, `buy`, `купити`, `будь ласка`, `треба`).
     5. Rejoin remaining tokens with a single space.

4. **Category Resolution Engine** (`domain/engine/CategoryResolver.kt`)
   - Function `resolveCategory(rawText: String, learnedCategories: List<LearnedCategory>): Category`
   - Steps:
     1. `normalizedKey = KeyNormalizer.normalize(rawText)`
     2. Check `learnedCategories`: Find exact match where `learned.matchKey == normalizedKey`. If found, return target `Category`.
     3. Check bundled stem dictionaries (`EnglishCategoryDictionary`, `UkrainianCategoryDictionary`): Search for matching stems/prefixes across both dictionaries. Select the entry with the longest matching stem length.
     4. If no stem match found, return `PredefinedCategory.OTHER`.

## Decisions

### 1. Entity IDs as String UUIDs
- **Decision**: Represent domain entity IDs as `String` (UUID format).
- **Rationale**: Keeps domain models agnostic of database ID generation strategies and allows offline UUID generation when creating items or sharing HTML files.
- **Alternatives Considered**: Auto-increment `Long` IDs (rejected due to offline cross-device key collision risks).

### 2. Stem Dictionaries in Kotlin Code
- **Decision**: Define stem-to-category mappings as static Kotlin maps in `commonMain` (`Map<String, String>` mapping stems to category IDs).
- **Rationale**: Instant execution, compile-time validation, zero file I/O overhead, and no async loading code needed.
- **Alternatives Considered**: JSON resource files loaded via Compose Multiplatform (rejected due to unnecessary async asset loading complexity for core domain logic).

### 3. Dual-Language Simultaneous Matching
- **Decision**: Evaluate both English and Ukrainian dictionaries for every lookup regardless of current `dictationLanguage` setting.
- **Rationale**: Users in multi-lingual households frequently mix English and Ukrainian items in the same list.

## Risks / Trade-offs

- **[Risk]** Over-stripping tokens when an item is a number (e.g. "7Up").
  - *Mitigation*: Normalizer retains non-unit/non-filler letter tokens (e.g. "up") which matches the dictionary.
- **[Risk]** Prefix false positives on short stems (e.g. "со" matching "сік").
  - *Mitigation*: Stems in dictionary are chosen with minimum length (>= 3 chars) and longest-match wins.
