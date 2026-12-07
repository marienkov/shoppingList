# iOS ShareSheet & launch screen implementation

| | |
|---|---|
| ID | `ios-share-impl` |
| Area | iOS Platform |
| Size | S |
| Wave | 2 |
| Status | Pending |
| Depends on | `platform-share-interface` (`ShareSheet`) |
| Unlocks | none |

## Surface units
- Splash Screen (`Splash screen.png` on iOS)

## Goal
Implement iOS `actual` `ShareSheet` using `UIActivityViewController` exporting local HTML file, plus iOS LaunchScreen setup.

## In scope
- iOS `actual class ShareSheet` creating `NSURL` file reference and presenting `UIActivityViewController` on key window's root UIViewController.
- iOS LaunchScreen storyboards / launch screen config.

## Out of scope
- Common share interface definition (`platform-share-interface`).
- Android platform sharing (`android-share-impl`).

## Builds on
- `platform-share-interface` contract and iOS UIKit framework.

## Provides
- Concrete iOS `ShareSheet` implementation for iOS app builds.

## Done when
- iOS app launches with launch screen theme and presents native `UIActivityViewController` with `.html` file attached.

## Decisions from the breakdown
- iOS share sheet exports single HTML file via standard `UIActivityViewController`.

## Open questions for the deep-dive session
- Managing root UIViewController reference safely from Compose Multiplatform on iOS.
