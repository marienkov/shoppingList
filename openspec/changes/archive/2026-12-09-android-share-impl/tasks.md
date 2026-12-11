# Tasks

## 1. Dependencies and FileProvider Configuration

- [x] 1.1 Add `androidx.core:core-splashscreen` dependency to `gradle/libs.versions.toml` and `composeApp/build.gradle.kts` (`androidMain.dependencies`).
- [x] 1.2 Create `composeApp/src/androidMain/res/xml/file_paths.xml` configuring `<cache-path name="shared_lists" path="shared_lists/" />`.
- [x] 1.3 Add `FileProvider` `<provider>` definition in `composeApp/src/androidMain/AndroidManifest.xml` with authority `${applicationId}.fileprovider`.

## 2. Android ShareSheet Implementation & Koin Wiring

- [x] 2.1 Implement `AndroidShareSheet` in `composeApp/src/androidMain/kotlin/com/marvol/shoppinglist/platform/share/AndroidShareSheet.kt` conforming to `ShareSheet`.
- [x] 2.2 Wire `AndroidShareSheet` into Android `PlatformShareModule` in `androidMain`.

## 3. Splash Screen Theme & MainActivity Integration

- [x] 3.1 Create `composeApp/src/androidMain/res/values/styles.xml` with `Theme.App.Starting` extending `Theme.SplashScreen` with `#fbfaf7` background and postSplashScreenTheme set to `@style/Theme.ShoppingList`.
- [x] 3.2 Update `MainActivity` theme in `AndroidManifest.xml` to `Theme.App.Starting` and call `installSplashScreen()` in `MainActivity.onCreate()`.
- [x] 3.3 Verify compilation and Gradle build for `:composeApp`.
