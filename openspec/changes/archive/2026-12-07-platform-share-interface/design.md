# Design: Platform ShareSheet Abstraction Interface

## Context

See `proposal.md` for motivation. The Shopping List app needs a clean, testable contract in `commonMain` for launching native share sheets.

## Goals / Non-Goals

**Goals:**
- Provide `SharePayload` model and `interface ShareSheet` in `commonMain` (`com.marvol.shoppinglist.platform.share`).
- Provide `FakeShareSheet` / `NoOpShareSheet` in `commonMain` for unit testing and common previews.
- Expose a Koin DI module (`platformShareModule` or binding) in `commonMain`.

**Non-Goals:**
- Implementing Android `FileProvider` / `Intent.ACTION_SEND` (covered in chunk `07-android-share-impl`).
- Implementing iOS `UIActivityViewController` / `NSURL` (covered in chunk `09-ios-share-impl`).

## Decisions

### Decision 1: Common Interface + Koin Injection over `expect class`
- **Choice**: Define `interface ShareSheet` and inject it via Koin constructor injection into ViewModels.
- **Rationale**: `interface` allows swapping in `FakeShareSheet` during unit tests in `commonTest` without relying on platform mocking tools.
- **Alternatives Considered**: Kotlin `expect class` / `expect fun` was rejected because it binds static platform implementations at compile-time, making ViewModel unit testing in pure JVM/commonTest harder.

### Decision 2: Payload Design (`SharePayload`)
- **Choice**:
  ```kotlin
  data class SharePayload(
      val filePath: String,
      val title: String,
      val message: String,
      val mimeType: String = "text/html"
  )
  ```
- **Rationale**: Keeps all export file metadata self-contained while remaining platform-neutral.

### Decision 3: Fire-and-Forget Function Signature
- **Choice**: `fun share(payload: SharePayload)`
- **Rationale**: Opening an OS share sheet transitions control to the host operating system. The app UI does not wait for asynchronous delivery or track whether the user selected WhatsApp vs Mail vs canceled.

## Risks / Trade-offs

- **[Risk]**: Path formatting differences between Android file paths and iOS URLs.
- **[Mitigation]**: Platform implementations (`android-share-impl` / `ios-share-impl`) will convert `filePath` string to `FileProvider` URI on Android and `NSURL` on iOS.

## Migration Plan

1. Create `SharePayload`, `ShareSheet` interface, and `FakeShareSheet` in `commonMain`.
2. Provide default DI module binding for `FakeShareSheet` / platform module placeholder.
