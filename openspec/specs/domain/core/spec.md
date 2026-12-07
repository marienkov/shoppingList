# domain/core Specification

## Purpose

Core domain data structures, key normalization, category resolution engine, and language settings for the offline-first shopping list application.

## Requirements

### Requirement: Domain Entities and Identifiers
The system SHALL define pure Kotlin data classes for domain entities (`ShoppingList`, `ShoppingItem`, `Category`, `LearnedCategory`, `AppSettings`) using `String` UUIDs as unique identifiers.

#### Scenario: Entity creation with UUID
- **WHEN** a new domain entity is created
- **THEN** it is assigned a non-empty `String` UUID identifier.

### Requirement: Dictation Language Settings
The system SHALL define `DictationLanguage` supporting `UKRAINIAN` and `ENGLISH` options mapped to ISO language codes (`"uk"` and `"en"`).

#### Scenario: Dictation language ISO code lookup
- **WHEN** `DictationLanguage.UKRAINIAN` or `DictationLanguage.ENGLISH` is accessed
- **THEN** it exposes the corresponding ISO language code `"uk"` or `"en"`.

### Requirement: Category Key Normalization
The system SHALL normalize item text by lowercasing, stripping digits and punctuation (preserving Ukrainian apostrophes `'`), removing unit and filler stop-words in Ukrainian and English, and trimming excess whitespace.

#### Scenario: Ukrainian quantity and unit removal
- **WHEN** raw text `"2.5 kg свіже м'ясо"` is normalized
- **THEN** the resulting normalized match key is `"свіже м'ясо"`.

#### Scenario: English quantity and unit removal
- **WHEN** raw text `"2 bottles of fresh milk"` is normalized
- **THEN** the resulting normalized match key is `"fresh milk"`.

### Requirement: Category Resolver Resolution Order
The system SHALL resolve categories by checking user `LearnedCategory` exact matches first, longest stem/prefix match across bundled English & Ukrainian dictionaries second, and defaulting to `"Other"` category when no match exists.

#### Scenario: Learned phrase override match
- **WHEN** a learned category entry exists for normalized key `"молоко"` mapped to category `"Dairy"`
- **THEN** `CategoryResolver` returns the `"Dairy"` category.

#### Scenario: Bundled dictionary prefix match
- **WHEN** phrase `"свіже яблуко"` is evaluated against bundled stem dictionaries
- **THEN** it matches prefix `"яблук"` and returns `"Fruit & Vegetables"`.

#### Scenario: Multi-language dictionary evaluation
- **WHEN** phrase `"apple pie"` is evaluated
- **THEN** stem prefix lookup searches both English and Ukrainian dictionaries simultaneously regardless of the active dictation language setting.

#### Scenario: Fallback category resolution
- **WHEN** an unmapped item `"xyz widget"` is evaluated with no learned override or dictionary stem match
- **THEN** `CategoryResolver` returns the `"Other"` category.

### Requirement: Fixed Category Display Order
The system SHALL enforce a fixed store-walk display sort order for predefined categories (*Fruit & Vegetables* → *Bakery* → *Dairy* → *Meat & Fish* → *Household* → *Other*).

#### Scenario: Category list sorting
- **WHEN** categories are retrieved for UI display or grouping
- **THEN** they are sorted according to their defined store-walk sort order values.
