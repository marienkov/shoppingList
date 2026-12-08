# Platform SpeechRecognizer abstraction interface

| | |
|---|---|
| ID | `platform-speech-interface` |
| Area | KMP Core & Persistence |
| Size | S |
| Wave | 1 |
| Status | Completed |
| Depends on | none |
| Unlocks | `android-speech-impl`, `ios-speech-impl` |

## Surface units
- none

## Goal
Define the common KMP `expect`/`actual` interface contract for platform speech recognition and event Flow streaming.

## In scope
- Common `SpeechRecognizer` interface and `SpeechEvent` sealed hierarchy (`Partial(text)`, `Utterance(text)`, `Error(cause)`).
- `SpeechRecognizer.listen(language: DictationLanguage): Flow<SpeechEvent>` API contract.
- Single-utterance hold-to-talk state machine semantics and ~0.5s audio tail buffer contract.

## Out of scope
- Android `SpeechRecognizer` API integration (`android-speech-impl`).
- iOS `SFSpeechRecognizer` / `AVAudioEngine` integration (`ios-speech-impl`).

## Builds on
- `kotlinx.coroutines` Flow in `commonMain`.

## Provides
- Speech recognition contract consumed by List Editor ViewModel (`feature-list-editor`).

## Done when
- Interface and sealed event hierarchy compile on `commonMain` with unit tests for state contracts.

## Decisions from the breakdown
- Speech recognizers operate per-utterance (one item per hold-to-talk press).
- Listens for an extra ~0.5s after press release to avoid clipping spoken item ends.

## Open questions for the deep-dive session
- Audio feedback signals (beeps/haptics) on start/stop dictation.
