# Design

## Context

The `platform/share-interface` specification defines `ShareSheet` in `commonMain`. Android requires platform implementation using `FileProvider` to safely share files with external apps via content URIs, as `file://` URIs cause `FileUriExposedException` on modern Android versions.

## Goals / Non-Goals

**Goals:**
- Implement `AndroidShareSheet` conforming to `ShareSheet` interface in `androidMain`.
- Expose `FileProvider` in `AndroidManifest.xml` with `<cache-path name="shared_lists" path="shared_lists/" />`.
- Clean up previous `.html` files in `cache/shared_lists` directory before creating/writing a new share file.
- Configure `androidx.core:core-splashscreen` with theme `Theme.App.Starting` (`#fbfaf7` background) and wire `installSplashScreen()` in `MainActivity.onCreate()`.
- Update Koin Android module to provide `AndroidShareSheet` as `ShareSheet`.

**Non-Goals:**
- iOS `ShareSheet` implementation (handled in `ios-share-impl`).
- HTML generation logic (handled in `domain-html-exporter`).

## Decisions

### Decision 1: Context injection and Intent flags for `AndroidShareSheet`
- **Choice**: Inject Application `Context` into `AndroidShareSheet` via Koin DI and add `FLAG_ACTIVITY_NEW_TASK` to chooser Intent.
- **Rationale**: Keeps `AndroidShareSheet` initialization decoupled from Activity lifecycle so it can be instantiated globally via Koin while safely launching the OS chooser.
- **Alternatives considered**: Passing Activity context via activity-retaining scoping, which adds unnecessary lifecycle complexity for simple share sheets.

### Decision 2: Cache file location and cleanup strategy
- **Choice**: Write/copy share files into `cacheDir / "shared_lists"` directory. Before writing a new share file, delete all existing `.html` files in `shared_lists`.
- **Rationale**: Prevents cache accumulation of old exported HTML lists over time, while keeping file sharing scope isolated under the dedicated `shared_lists` cache path mapped in `FileProvider`.
- **Alternatives considered**: Unbounded cache storage relying solely on OS eviction.

### Decision 3: `FileProvider` configuration
- **Choice**: Register `androidx.core.content.FileProvider` in `AndroidManifest.xml` with authority `${applicationId}.fileprovider` mapped to `res/xml/file_paths.xml`.
- **Rationale**: Standard Android approach for sharing private files with external applications (e.g. messaging apps, mail clients).

### Decision 4: Splash Screen Theme Integration
- **Choice**: Add `androidx.core:core-splashscreen:1.0.1` dependency, define `Theme.App.Starting` extending `Theme.SplashScreen` with `windowSplashScreenBackground` set to `#fbfaf7` (matching app `bg` design token) and `postSplashScreenTheme` set to `@style/Theme.ShoppingList`, and invoke `installSplashScreen()` before `super.onCreate()` in `MainActivity.kt`.
- **Rationale**: Follows official Android Splash Screen recommendations, eliminating visual jank/flicker during app launch.

## Risks / Trade-offs

- [Risk] Receiving application cannot read content URI if `FLAG_GRANT_READ_URI_PERMISSION` is missing on chooser Intent. → **Mitigation**: Ensure `Intent.createChooser` intent flags explicitly include `FLAG_GRANT_READ_URI_PERMISSION`.
- [Risk] `FileProvider` authority mismatch across build variants. → **Mitigation**: Use `${applicationId}.fileprovider` in `AndroidManifest.xml` and dynamically in `AndroidShareSheet` via `context.packageName + ".fileprovider"`.
