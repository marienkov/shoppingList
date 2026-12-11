# Android ShareSheet & launch screen implementation

| | |
|---|---|
| ID | `android-share-impl` |
| Area | Android Platform |
| Size | S |
| Wave | 2 |
| Status | Completed |
| Depends on | `platform-share-interface` (`ShareSheet`) |
| Unlocks | none |

## Surface units
- Splash Screen (`Splash screen.png` on Android)

## Goal
Implement Android `actual` `ShareSheet` using `Intent.ACTION_SEND` and `FileProvider`, plus Android `SplashScreen` API setup.

## In scope
- Android `actual class ShareSheet` implementation writing HTML payload to cache directory and launching `Intent.createChooser()`.
- Android `FileProvider` manifest entry and XML file paths config.
- Android `androidx.core.splashscreen.SplashScreen` theme integration.

## Out of scope
- Common share interface definition (`platform-share-interface`).
- iOS platform sharing (`ios-share-impl`).

## Builds on
- `platform-share-interface` contract and Android SDK framework.

## Provides
- Concrete Android `ShareSheet` implementation for Android app builds.

## Done when
- Android app launches with native splash theme and successfully opens native Intent chooser with `.html` file attached.

## Decisions from the breakdown
- Splash screen uses standard Android `SplashScreen` API without artificial delays.

## Open questions for the deep-dive session
- Cache cleanup strategy for exported `.html` files in Android cache folder.
