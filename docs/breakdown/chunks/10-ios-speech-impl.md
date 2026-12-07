# iOS Speech framework platform implementation

| | |
|---|---|
| ID | `ios-speech-impl` |
| Area | iOS Platform |
| Size | M |
| Wave | 2 |
| Status | Pending |
| Depends on | `platform-speech-interface` (`SpeechRecognizer`) |
| Unlocks | none |

## Surface units
- none

## Goal
Implement iOS `actual` `SpeechRecognizer` using iOS `SFSpeechRecognizer` and `AVAudioEngine` with permission handling and audio tail buffer.

## In scope
- iOS `actual class SpeechRecognizer` wrapping `SFSpeechRecognizer`, `AVAudioEngine`, and `SFSpeechAudioBufferRecognitionRequest`.
- Requesting `NSMicrophoneUsageDescription` and `NSSpeechRecognitionUsageDescription` permissions.
- Implementation of ~0.5s audio tail buffer after hold-to-talk button release.
- Language locale selection (Ukrainian `uk-UA` / English `en-US`).

## Out of scope
- Common speech interface contract (`platform-speech-interface`).
- Android speech implementation (`android-speech-impl`).

## Builds on
- `platform-speech-interface` contract and iOS Speech / AVFoundation frameworks.

## Provides
- Concrete iOS `SpeechRecognizer` implementation for iOS builds.

## Done when
- iOS simulator/device tests verify permission prompts, audio buffer capture, utterance emission, and error handling.

## Decisions from the breakdown
- Requires both microphone and speech recognition permission prompts on iOS.

## Open questions for the deep-dive session
- Speech recognition request cancellation handling when user releases mic button quickly.
