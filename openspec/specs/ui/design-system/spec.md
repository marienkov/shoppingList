# ui/design-system Specification

## Purpose

Provides Compose Multiplatform design tokens (colors, typography, spacing, radii) and reusable UI primitives for Android and iOS screens, ensuring visual consistency, system light/dark theme compliance, and minimum 48dp touch targets.

## Requirements

### Requirement: Theme and Color Scheme Tokens
The system SHALL provide light and dark color schemes matching the app's specification tokens (`bg`: `#fbfaf7` / `#111412`, `surface`: `#ffffff` / `#1a1c1a`, `surfaceAlt`: `#eef3ef`, `accent`: `#2f6b4f`, `onAccent`: `#ffffff`, `newHighlight`: `#e6f1ea`, `danger`: `#a23b2a`, `text`: `#1d2420`, `textMuted`: `#5f6a64`, `line`: `#e2e0d8`).

#### Scenario: Light theme color scheme applied
- **WHEN** the system theme is set to light
- **THEN** `AppTheme.colors` provides light mode background (`#fbfaf7`), surface (`#ffffff`), accent (`#2f6b4f`), and text colors (`#1d2420`).

#### Scenario: Dark theme color scheme applied
- **WHEN** the system theme is set to dark
- **THEN** `AppTheme.colors` provides dark mode background (`#111412`), dark surface (`#1a1c1a`), and dark-adapted accent (`#7cbd99`) and text colors (`#e2e3de`).

### Requirement: Typography Scale Tokens
The system SHALL define a complete typography scale matching design specifications (Display 28/700, Title 22/700, Subtitle 20/600, Card Title 18/600, Body 17/400, Secondary 14/400, Overline 13/600, Caption 12/400).

#### Scenario: Applying body typography
- **WHEN** text is rendered with `AppTheme.typography.body`
- **THEN** it applies font size 17sp with weight 400.

#### Scenario: Applying display typography
- **WHEN** text is rendered with `AppTheme.typography.display`
- **THEN** it applies font size 28sp with weight 700.

### Requirement: Radii and Spacing Tokens
The system SHALL define standard corner radii tokens (Cards 14dp, Pills 24dp–28dp, Dialogs 28dp) and standard spacing padding scale (4dp, 8dp, 12dp, 16dp, 24dp, 32dp).

#### Scenario: Accessing card radius
- **WHEN** a component queries `AppTheme.corners.card`
- **THEN** it receives 14dp rounded corners.

#### Scenario: Accessing dialog radius
- **WHEN** a component queries `AppTheme.corners.dialog`
- **THEN** it receives 28dp rounded corners.

### Requirement: Design Token Access via CompositionLocal
The system SHALL expose custom design tokens via `AppTheme` composition locals (`AppTheme.colors`, `AppTheme.typography`, `AppTheme.corners`, `AppTheme.spacing`) integrated with standard `MaterialTheme`.

#### Scenario: Reading tokens inside composable hierarchy
- **WHEN** a custom composable accesses `AppTheme.colors.accent` or `AppTheme.spacing.medium`
- **THEN** it receives the current theme values provided by `ShoppingListTheme`.

### Requirement: Hold-to-Talk Mic Button Component
The system SHALL provide a 64dp Hold-to-Talk Mic Button (`HoldToTalkMicButton`) primitive that scales up (64dp to 72dp) with an animated pulsing outer ring and accent color shift when pressed or held.

#### Scenario: Mic button idle state
- **WHEN** the mic button is not pressed
- **THEN** it displays at 64dp diameter in standard accent/surface styling without pulsing animation.

#### Scenario: Mic button held/active state
- **WHEN** the user presses and holds the mic button
- **THEN** it animates to 72dp diameter, shifts to active recording accent styling, and displays a pulsing outer ring animation.

### Requirement: Touch Target Row Component
The system SHALL provide a row container primitive (`TouchTargetRow`) enforcing a minimum touch target height of 48dp (with standard row height range 48dp–52dp).

#### Scenario: Row target height compliance
- **WHEN** any item or settings row is rendered using `TouchTargetRow`
- **THEN** its layout height is guaranteed to be at least 48dp for accessibility.

### Requirement: Category Header Pill Component
The system SHALL provide a `CategoryHeaderPill` component styled with a pill shape (24dp–28dp corner radii), distinct category background, and overline/caption typography.

#### Scenario: Category header display
- **WHEN** a category name is rendered using `CategoryHeaderPill`
- **THEN** it displays inside a 24dp rounded pill with secondary background styling and 13sp font styling.

### Requirement: Undo Snackbar Banner Component
The system SHALL provide an `UndoSnackbarBanner` component and `UndoSnackbarHost` container for displaying item deletion notifications with an explicit 5-second auto-dismiss timer and an "Undo" action.

#### Scenario: Showing undo snackbar on deletion
- **WHEN** an item deletion triggers `UndoSnackbarHost`
- **THEN** it renders `UndoSnackbarBanner` with deleted item text, an "Undo" button, and auto-dismisses after 5 seconds.

### Requirement: Dialog Container Component
The system SHALL provide a `ShoppingListDialog` container component styled with 28dp rounded corners, background elevation, and standard dialog padding.

#### Scenario: Displaying dialog container
- **WHEN** a modal dialog is rendered with `ShoppingListDialog`
- **THEN** it uses 28dp corner radii and surface color matching the current theme.

### Requirement: Component and Theme Previews
The system SHALL provide Compose `@Preview` composables in `commonMain` for all design system primitives and token scales covering both light and dark themes.

#### Scenario: Light theme component preview
- **WHEN** a developer views component previews in light mode
- **THEN** the preview renders the component styled with light theme colors (`AppTheme.colors`) and design tokens.

#### Scenario: Dark theme component preview
- **WHEN** a developer views component previews in dark mode
- **THEN** the preview renders the component styled with dark theme colors (`AppTheme.colors`) and dark surface contrast.
