# Spec Delta: Platform ShareSheet Abstraction Interface

## Purpose

Provides a unified Kotlin Multiplatform interface and data model (`ShareSheet` & `SharePayload`) in `commonMain` to trigger native OS share sheet file exports.

## ADDED Requirements

### Requirement: SharePayload Data Structure
The `SharePayload` model SHALL encapsulate all necessary information required to share an exported HTML checklist file across platform targets.

#### Scenario: Instantiating SharePayload
- **WHEN** a feature component creates a `SharePayload` with a local HTML file path, title, and recommendation message
- **THEN** `SharePayload` holds immutable properties `filePath`, `title`, `message`, and default `mimeType` `"text/html"`

### Requirement: Common ShareSheet Interface
The `ShareSheet` abstraction SHALL define a fire-and-forget `share` function accepting a `SharePayload`.

#### Scenario: ViewModel invoking share action
- **WHEN** a ViewModel invokes `ShareSheet.share(payload)`
- **THEN** the call delegates to the platform implementation without blocking or returning an error result

### Requirement: FakeShareSheet Test Stub
The system SHALL provide a `FakeShareSheet` stub implementation in `commonMain` for unit tests and common preview rendering.

#### Scenario: Unit testing share invocation
- **WHEN** `FakeShareSheet.share(payload)` is called in unit tests
- **THEN** the payload is recorded in memory without throwing exceptions or invoking platform native APIs
