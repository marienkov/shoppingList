# Tasks

## 1. Domain Entities & Value Objects

- [x] 1.1 Create domain model data classes (`ShoppingList`, `ShoppingItem`, `Category`, `LearnedCategory`, `AppSettings`) and `DictationLanguage` enum in `composeApp/src/commonMain/kotlin/com/marvol/shoppinglist/domain/model/`, and verify all fields compile cleanly.
- [x] 1.2 Define predefined store-walk categories (`PredefinedCategory`) with fixed sort orders 1 to 6 in `composeApp/src/commonMain/kotlin/com/marvol/shoppinglist/domain/model/Category.kt`, and verify category order matches store-walk specification (*Fruit & Vegetables* → *Bakery* → *Dairy* → *Meat & Fish* → *Household* → *Other*).

## 2. Key Normalizer & Dictionaries

- [x] 2.1 Implement `KeyNormalizer` in `composeApp/src/commonMain/kotlin/com/marvol/shoppinglist/domain/engine/KeyNormalizer.kt` handling lowercasing, non-letter stripping (preserving Ukrainian apostrophe `'`), stop-words removal (units and filler words in EN and UK), and whitespace collapsing. Verify with unit tests in `commonTest`.
- [x] 2.2 Create bundled stem dictionaries for English (`EnglishCategoryDictionary`) and Ukrainian (`UkrainianCategoryDictionary`) mapping word stems to category IDs in `composeApp/src/commonMain/kotlin/com/marvol/shoppinglist/domain/engine/dictionaries/`.

## 3. Category Resolver Engine & Verification

- [x] 3.1 Implement `CategoryResolver` in `composeApp/src/commonMain/kotlin/com/marvol/shoppinglist/domain/engine/CategoryResolver.kt` evaluating learned category exact overrides, longest dictionary stem matches across EN and UK, and fallback to `OTHER`.
- [x] 3.2 Add unit tests in `composeApp/src/commonTest/kotlin/com/marvol/shoppinglist/domain/CategoryResolverTest.kt` verifying exact learned overrides, longest stem matching, multi-language lookup, fallback resolution, and store-walk category sorting. Run `./gradlew :composeApp:desktopTest` or unit test task to verify all tests pass.
