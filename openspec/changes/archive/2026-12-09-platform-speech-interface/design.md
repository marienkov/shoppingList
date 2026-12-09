# Design: Platform SpeechRecognizer Interface

## Architectural Context
The platform speech interface lives in `composeApp/src/commonMain/kotlin/com/marvol/shoppinglist/platform/speech/`. It provides a platform-agnostic interface that shared ViewModels (`feature-list-editor`) consume without knowing whether the platform is Android (`SpeechRecognizer`) or iOS (`SFSpeechRecognizer`).

## Key Decisions
1. **Event Hierarchy**: `SpeechEvent` is a sealed interface (`Partial`, `Utterance`, `Error`). Errors use a typed `SpeechError` hierarchy rather than raw exceptions.
2. **Flow Streaming**: `listen(language): Flow<SpeechEvent>` delivers reactive events to the caller.
3. **Explicit Stop**: `stopListening()` allows explicitly stopping recognition in addition to Flow cancellation.
4. **Test Double**: `FakeSpeechRecognizer` uses `MutableSharedFlow(replay = 64, extraBufferCapacity = 64)` to reliably record and replay events in test scopes.
5. **Koin Module**: `platformSpeechModule` binds `FakeSpeechRecognizer` to `SpeechRecognizer` in commonMain.
