# Proposal

## Why

To support sharing generated HTML shopping list files on Android devices and provide a seamless app launch experience matching the app's brand, we need concrete Android implementations for the `ShareSheet` interface (using Android's `FileProvider` and `Intent.ACTION_SEND` chooser) and the Android system Splash Screen (using `androidx.core:core-splashscreen`).

## What Changes

- Add `androidx.core:core-splashscreen` dependency to `androidMain`.
- Configure `FileProvider` in `AndroidManifest.xml` and create `res/xml/file_paths.xml` exposing the `cache/shared_lists` path.
- Implement `AndroidShareSheet` conforming to `ShareSheet` interface in `androidMain`, cleaning up previous share files in `cache/shared_lists`, generating content URIs via `FileProvider`, and launching `Intent.ACTION_SEND` chooser with `Intent.FLAG_ACTIVITY_NEW_TASK` and `FLAG_GRANT_READ_URI_PERMISSION`.
- Bind `AndroidShareSheet` in `androidMain` Koin module as `ShareSheet`.
- Implement `Theme.App.Starting` in Android resource styles with window splash background `#fbfaf7` and wire `installSplashScreen()` in `MainActivity.onCreate()`.

## Capabilities

### New Capabilities
- `platform/android-share`: Android native implementation of `ShareSheet` using `FileProvider` and system splash screen configuration.

### Modified Capabilities

## Impact

- `composeApp/src/androidMain` code, `AndroidManifest.xml`, resource styles, and `build.gradle.kts` dependencies.
