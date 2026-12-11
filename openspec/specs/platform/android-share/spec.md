# platform/android-share Specification

## Purpose
Provides Android-specific platform implementations for native file sharing via Android FileProvider and Intent.ACTION_SEND chooser, as well as system splash screen styling.

## Requirements

### Requirement: Android ShareSheet Implementation
The Android `ShareSheet` implementation SHALL copy/write the target HTML payload to `cacheDir/shared_lists`, clean up any previously generated `.html` files in `cacheDir/shared_lists` prior to sharing, resolve content URIs via `FileProvider`, and trigger the Android system share chooser intent.

#### Scenario: Triggering share action on Android
- **WHEN** `ShareSheet.share(payload)` is called on an Android device
- **THEN** previous `.html` files in `cache/shared_lists` are removed, the file at `payload.filePath` is made accessible via `FileProvider.getUriForFile`, and an `Intent.ACTION_SEND` chooser is launched with `Intent.FLAG_ACTIVITY_NEW_TASK` and `FLAG_GRANT_READ_URI_PERMISSION`.

### Requirement: Android FileProvider Configuration
The Android manifest and XML paths configuration SHALL define a `FileProvider` mapping `cache/shared_lists` for secure file uri sharing.

#### Scenario: Generating content URI for shared file
- **WHEN** `FileProvider.getUriForFile` is called for a file located under `cacheDir/shared_lists`
- **THEN** a valid `content://` URI with authority `${applicationId}.fileprovider` is returned.

### Requirement: Android System Splash Screen
The Android application SHALL use `androidx.core:core-splashscreen` with theme `Theme.App.Starting` set to window background `#fbfaf7` and call `installSplashScreen()` in `MainActivity.onCreate()`.

#### Scenario: Launching the app on Android
- **WHEN** the Android application is launched
- **THEN** `installSplashScreen()` renders the brand splash theme with background `#fbfaf7` before switching to `Theme.ShoppingList`.
