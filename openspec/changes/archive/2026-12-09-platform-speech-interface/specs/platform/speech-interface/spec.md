# platform/speech-interface Specification

## Purpose

Provides a unified Kotlin Multiplatform interface, event streaming Flow, error model, and test double (`SpeechRecognizer`, `SpeechEvent`, `SpeechError`, `FakeSpeechRecognizer`) in `commonMain` to support voice recognition across Android and iOS.

## ADDED Requirements

### Requirement: SpeechRecognizer Common Interface
The `SpeechRecognizer` interface SHALL define functions to check availability (`isAvailable`), verify permissions (`isPermissionGranted`), stream speech recognition events (`listen`), and explicitly stop recognition (`stopListening`).

#### Scenario: Checking availability and permissions
- **WHEN** components check speech recognizer capabilities
- **THEN** `isAvailable()` and `isPermissionGranted()` return `Boolean` flags indicating hardware availability and OS permission status.

#### Scenario: Listening for dictation events
- **WHEN** `listen(language)` is invoked with a valid `DictationLanguage`
- **THEN** it returns a `Flow<SpeechEvent>` emitting interim partials, final utterances, or typed speech errors for the given language.

#### Scenario: Explicitly stopping speech recognition
- **WHEN** `stopListening()` is invoked
- **THEN** the active recognition session is signaled to stop and finalize processing.

### Requirement: SpeechEvent and SpeechError Data Structures
The system SHALL define sealed interfaces `SpeechEvent` (`Partial`, `Utterance`, `Error`) and `SpeechError` (`PermissionDenied`, `NoSpeechDetected`, `LanguageNotSupported`, `ServiceUnavailable`, `Unknown`).

#### Scenario: Emitting partial hypothesis
- **WHEN** interim speech hypothesis is recognized
- **THEN** a `SpeechEvent.Partial(text)` event is emitted with the partial text string.

#### Scenario: Emitting final utterance
- **WHEN** a complete spoken utterance is finalized
- **THEN** a `SpeechEvent.Utterance(text)` event is emitted with the recognized item text.

#### Scenario: Emitting typed speech error
- **WHEN** speech recognition fails due to permissions, no speech, or unavailable service
- **THEN** a `SpeechEvent.Error(error)` event is emitted containing a typed `SpeechError` instance.

### Requirement: FakeSpeechRecognizer Test Double
The system SHALL provide a `FakeSpeechRecognizer` stub implementation in `commonMain` with configurable availability flags, event emission methods, and invocation state tracking for unit tests.

#### Scenario: Simulating speech events in tests
- **WHEN** `emitPartial`, `emitUtterance`, or `emitError` is called on `FakeSpeechRecognizer`
- **THEN** the events are emitted to active `listen` Flow collectors in order.

#### Scenario: Tracking recognizer listening state and language
- **WHEN** `listen(language)` is called on `FakeSpeechRecognizer`
- **THEN** `isListening` becomes `true` and `lastListenedLanguage` records the passed language until collection completes or `reset()` is invoked.
