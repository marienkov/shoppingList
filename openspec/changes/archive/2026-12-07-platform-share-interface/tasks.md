# Tasks: Platform ShareSheet Abstraction Interface

## 1. Domain Models & Abstraction Contract

- [x] 1.1 Create `SharePayload` data class in `commonMain` under `com.marvol.shoppinglist.platform.share` and verify `commonMain` compiles cleanly.
- [x] 1.2 Create `interface ShareSheet` in `commonMain` defining `fun share(payload: SharePayload)` and verify project compilation.

## 2. Test Stub & DI Wiring

- [x] 2.1 Implement `FakeShareSheet` in `commonMain` recording shared payloads in memory for testing.
- [x] 2.2 Add unit tests in `commonTest` verifying `FakeShareSheet` payload recording and verify `:composeApp:testDebugUnitTest` passes.
- [x] 2.3 Create `PlatformShareModule` Koin DI binding in `commonMain` providing `ShareSheet` abstraction and verify build.
