# Compose Multiplatform design system & theme

| | |
|---|---|
| ID | `ui-design-system` |
| Area | KMP UI & Presentation |
| Size | M |
| Wave | 1 |
| Status | Completed |
| Depends on | none |
| Unlocks | `ui-nav-shell` |

## Surface units
- none

## Goal
Implement the Compose Multiplatform Material 3 design tokens (colors, typography, spacing, radii) and custom UI primitives.

## In scope
- Color palette setup (`bg`: #fbfaf7, `surface`: #ffffff, `accent`: #2f6b4f, `danger`: #a23b2a, etc.) for light and dark themes.
- Typography scale (Display 28/700, Title 22/700, Body 17/400, etc.).
- Corner radii tokens (14dp cards, 24–28dp pills, 28dp dialogs).
- Custom reusable composables: 64dp Hold-to-Talk Mic Button, 48dp Touch Target rows, Category Header Pill, Snackbar host, and Dialog containers.

## Out of scope
- Screen-level ViewModels and navigation wiring (`ui-nav-shell`, `feature-*`).

## Builds on
- Compose Multiplatform Material 3 library in `commonMain`.

## Provides
- Theme wrapper (`ShoppingListTheme`) and design system components used by all screens.

## Done when
- Compose UI tooling previews render all components and typography scales in both light and dark themes.

## Decisions from the breakdown
- Touch targets must be at least 48dp; row heights 48–52dp; mic button 64dp.
- Follows system light and dark theme setting.

## Open questions for the deep-dive session
- Mic button pulse/recording animation styling.
