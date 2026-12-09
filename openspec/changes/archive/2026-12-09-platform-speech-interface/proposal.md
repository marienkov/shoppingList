# Proposal

## Why

The application requires speech recognition to enable voice-driven shopping list item entry (hold-to-talk mic button). A platform-agnostic abstraction in `commonMain` is required so the shared UI layer and ViewModels can stream speech events and check recognizer status without depending directly on Android or iOS native speech APIs.

## What Changes

- Define common `SpeechRecognizer` interface in `commonMain` with status queries (`isAvailable`, `isPermissionGranted`), dictation entry point (`listen`), and explicit `stopListening`.
- Define `SpeechEvent` sealed interface hierarchy (`Partial`, `Utterance`, `Error`).
- Define `SpeechError` typed error hierarchy (`PermissionDenied`, `NoSpeechDetected`, `LanguageNotSupported`, `ServiceUnavailable`, `Unknown`).
- Provide `FakeSpeechRecognizer` stub implementation for unit testing and commonMain bindings.
- Provide `platformSpeechModule` Koin DI module.

## Capabilities

### New Capabilities
- `platform/speech-interface`: Common Kotlin Multiplatform interface and event streaming contracts for platform speech recognition.

### Modified Capabilities

## Impact

- `composeApp/src/commonMain/kotlin/com/marvol/shoppinglist/platform/speech/`
- Koin dependency injection module `platformSpeechModule`
