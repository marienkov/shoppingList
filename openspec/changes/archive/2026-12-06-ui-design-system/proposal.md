# Proposal

## Why

The Shopping List app requires a cohesive, accessible, and responsive Compose Multiplatform design system across Android and iOS. Establishing core design tokens (colors, typography, spacing, radii) and reusable UI primitives ensures consistent branding, touch target compliance (>= 48dp, 64dp hold-to-talk mic), and seamless light/dark mode support before building screen-level features.

## What Changes

- **Theme & Color Tokens**: Implement light theme palette (`bg`: `#fbfaf7`, `surface`: `#ffffff`, `surfaceAlt`: `#eef3ef`, `accent`: `#2f6b4f`, `onAccent`: `#ffffff`, `newHighlight`: `#e6f1ea`, `danger`: `#a23b2a`, `text`: `#1d2420`, `textMuted`: `#5f6a64`, `line`: `#e2e0d8`) and standard dark theme palette (`bg`: `#111412`, `surface`: `#1a1c1a`, etc.).
- **Typography Tokens**: Implement complete typography scale (Display 28/700, Title 22/700, Subtitle 20/600, Card Title 18/600, Body 17/400, Secondary 14/400, Overline 13/600 caps, Caption 12/400).
- **Radii & Spacing Tokens**: Corner radii (14dp cards, 24–28dp pills, 28dp dialogs) and standard padding scale (4dp, 8dp, 12dp, 16dp, 24dp, 32dp).
- **Token Access via CompositionLocal**: Expose custom tokens via `AppTheme` (`AppTheme.colors`, `AppTheme.typography`, `AppTheme.corners`, `AppTheme.spacing`) integrated with standard `MaterialTheme`.
- **UI Primitives**:
  - `HoldToTalkMicButton`: 64dp mic button with animated pulsing outer ring, scaling (64dp -> 72dp), and accent color shift when pressed/held.
  - `TouchTargetRow`: Reusable row container guaranteeing minimum 48–52dp touch target heights.
  - `CategoryHeaderPill`: Category grouping header component with pill styling.
  - `UndoSnackbarBanner` / `UndoSnackbarHost`: 5-second Undo snackbar banner for item deletion.
  - `ShoppingListDialog`: Reusable dialog container with 28dp rounded corners.
- **Compose Previews**: Provide `@Preview` functions for light and dark themes across all component primitives and the full design system showcase.

## Capabilities

### New Capabilities
- `ui/design-system`: Compose Multiplatform Material 3 theme wrapper, custom CompositionLocal tokens, reusable design system UI primitives, and Compose `@Preview` composables.

### Modified Capabilities
(None)

## Impact

- Codebase: Updates existing theme files under `composeApp/src/commonMain/kotlin/com/marvol/shoppinglist/ui/theme/` and adds new component primitives under `composeApp/src/commonMain/kotlin/com/marvol/shoppinglist/ui/components/`.
- Dependencies: Uses Compose Multiplatform Material 3 and Animation APIs in `commonMain`.
- Systems: Unlocks `ui-nav-shell` and subsequent feature screen implementations.
