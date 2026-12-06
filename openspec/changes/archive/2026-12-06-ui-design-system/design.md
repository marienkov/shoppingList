# Design

## Context

The Shopping List app relies on Compose Multiplatform in `commonMain` for shared UI across Android and iOS. Standard Jetpack Compose Material 3 theme properties need custom token additions for specific brand semantics (`bg`, `surfaceAlt`, `line`, `newHighlight`, `danger`) and explicit layout dimensions (radii and touch target constraints).

See `proposal.md` for overall motivation and `specs/ui/design-system/spec.md` for behavioral requirements.

## Goals / Non-Goals

**Goals:**
- Implement `AppColors` data structure mapping light (`#fbfaf7` bg, `#ffffff` surface, `#2f6b4f` accent, `#a23b2a` danger, etc.) and dark (`#111412` bg, `#1a1c1a` surface, `#7cbd99` accent, etc.) themes.
- Implement `AppTypography` scale (Display 28/700, Title 22/700, Subtitle 20/600, Card Title 18/600, Body 17/400, Secondary 14/400, Overline 13/600, Caption 12/400).
- Implement `AppCorners` (14dp cards, 24dp/28dp pills, 28dp dialogs) and `AppSpacing` (4dp, 8dp, 12dp, 16dp, 24dp, 32dp).
- Provide `CompositionLocal` static providers (`LocalAppColors`, `LocalAppTypography`, `LocalAppCorners`, `LocalAppSpacing`) accessed via unified `AppTheme` singleton object alongside `MaterialTheme`.
- Build 5 core reusable UI primitives: `HoldToTalkMicButton` (64dp -> 72dp scale + pulsing outer ring + accent shift), `TouchTargetRow` (min 48dp height), `CategoryHeaderPill`, `UndoSnackbarBanner` / `UndoSnackbarHost`, and `ShoppingListDialog`.
- Provide `@Preview` composables for all design system components and showcase in `commonMain` supporting light and dark modes for IDE visual verification.

**Non-Goals:**
- Navigation shell, screen-level ViewModels, or state management (scoped to `ui-nav-shell` and `feature-*` chunks).
- Platform-native speech recognition or permission handling.

## Decisions

### Decision 1: Custom CompositionLocal Token Provider (`AppTheme`)
**Approach**: Expose custom tokens (`AppColors`, `AppTypography`, `AppCorners`, `AppSpacing`) via `CompositionLocalProvider` within `ShoppingListTheme`, and map foundational colors (`primary`, `background`, `surface`, `error`) into `MaterialTheme.colorScheme`.

**Rationale**: `MaterialTheme` provides standard colors, but does not natively include brand-specific tokens like `surfaceAlt`, `newHighlight`, `line`, or custom corner radii scales. Exposing `AppTheme.colors`, `AppTheme.corners`, `AppTheme.spacing` guarantees type-safe access across common composables.

**Alternatives Considered**:
- *Extending Material3 `ColorScheme` only*: Would require piggybacking custom semantic colors into unused M3 roles (like `tertiary` or `surfaceVariant`), causing confusion and loss of explicit token naming.

### Decision 2: Hold-to-Talk Mic Button Animation Architecture
**Approach**: Use `animateDpAsState` for button scaling (64dp -> 72dp) and `rememberInfiniteTransition` for pulsing semi-transparent ring animation when `isListening` is true.

**Rationale**: Reactive Compose animation primitives ensure smooth 60/120 FPS hardware-accelerated transitions on both Android and iOS without thread blocking.

**Alternatives Considered**:
- *Static color change only*: Harder for users to discern holding/recording state.
- *Canvas custom drawing*: Higher maintenance overhead compared to standard Compose `Box` layout with `graphicsLayer` / `drawBehind` modifiers.

### Decision 3: Touch Target Enforcement (`TouchTargetRow`)
**Approach**: Wrap row items in `TouchTargetRow` with `Modifier.defaultMinSize(minHeight = 48.dp)` and standard vertical alignment.

**Rationale**: Mandates 48dp minimum touch target compliance for row items across the app as required by accessibility guidelines and design wireframes.

## Risks / Trade-offs

- **[Risk] Font scaling on platform locales** → *Mitigation*: Use `sp` units for all typography styles so user accessibility font scaling settings are respected naturally.
- **[Risk] Recomposition overhead of CompositionLocals** → *Mitigation*: Use `staticCompositionLocalOf` for static tokens (`AppCorners`, `AppSpacing`) and standard composition locals for theme colors, preventing unnecessary recomposition trees.
