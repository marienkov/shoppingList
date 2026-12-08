# Proposal: Platform ShareSheet Abstraction Interface

## Why

The Shopping List app exports offline HTML checklist files to share via instant messaging and email. To allow feature ViewModels in shared `commonMain` code to invoke the native OS share sheet without depending on platform-specific code, we need a common, testable `ShareSheet` interface contract.

## What Changes

- Define `SharePayload` data class in `commonMain` (`filePath`, `title`, `message`, `mimeType`).
- Define `interface ShareSheet` in `commonMain` with fire-and-forget `share(payload: SharePayload)` contract.
- Provide a `FakeShareSheet` / `NoOpShareSheet` in `commonMain` for unit testing and non-mobile preview environments.
- Bind `ShareSheet` abstraction in Koin DI module structure for common consumption.

## Capabilities

### New Capabilities
- `platform/share-interface`: Defines common KMP `ShareSheet` interface, `SharePayload` data model, and fake/noop stubs for sharing exported HTML checklists.

### Modified Capabilities
*(None - existing capabilities `domain/core` and `ui/design-system` are unaffected.)*

## Impact

- **Affected Code**: `composeApp/src/commonMain/kotlin/com/marvol/shoppinglist/` (new `platform` or `core/share` package).
- **APIs**: Introduces `ShareSheet` interface and `SharePayload` data class.
- **Dependencies**: Pure KMP Kotlin / `commonMain` code with Koin DI binding. Unlocks platform-specific share implementations (`android-share-impl` and `ios-share-impl`).
