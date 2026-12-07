# Android SpeechRecognizer platform implementation

| | |
|---|---|
| ID | `android-speech-impl` |
| Area | Android Platform |
| Size | M |
| Wave | 2 |
| Status | Pending |
| Depends on | `platform-speech-interface` (`SpeechRecognizer`) |
| Unlocks | none |

## Surface units
- none

## Goal
Implement Android `actual` `SpeechRecognizer` using Android `android.speech.SpeechRecognizer` with `RECORD_AUDIO` permission handling, audio tail buffer, and online fallback.

## In scope
- Android `actual class SpeechRecognizer` wrapping `android.speech.SpeechRecognizer` and `RecognitionListener`.
- `RECORD_AUDIO` runtime permission check and request helper.
- Implementation of ~0.5s audio tail buffer after hold-to-talk button release.
- Local offline recognition preference with online fallback and error status mapping.

## Out of scope
- Common speech interface contract (`platform-speech-interface`).
- iOS speech framework implementation (`ios-speech-impl`).

## Builds on
- `platform-speech-interface` contract and Android Speech SDK APIs.

## Provides
- Concrete Android `SpeechRecognizer` implementation for Android builds.

## Done when
- Android device/emulator integration tests verify permission check, microphone audio recording, utterance emission, and error handling.

## Decisions from the breakdown
- Speech recognition prefers local offline speech recognition; falls back to online recognition if offline model is missing.

## Open questions for the deep-dive session
- Behavior when Android device has neither offline speech pack nor network connection.
