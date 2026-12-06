# Tasks

## 1. Design Tokens & Theme Setup

- [x] 1.1 Implement `AppColors`, `AppTypography`, `AppCorners`, and `AppSpacing` tokens under `composeApp/src/commonMain/kotlin/com/marvol/shoppinglist/ui/theme/` matching specifications and verify compilation.
- [x] 1.2 Setup `CompositionLocal` providers (`LocalAppColors`, `LocalAppTypography`, `LocalAppCorners`, `LocalAppSpacing`) and update `ShoppingListTheme` to provide `AppTheme` and MaterialTheme schemes, verifying theme token access.

## 2. Reusable UI Component Primitives

- [x] 2.1 Implement `HoldToTalkMicButton` (64dp hold-to-talk button with 72dp scaling, active pulsing outer ring, accent color shift, and light/dark `@Preview` functions) under `composeApp/src/commonMain/kotlin/com/marvol/shoppinglist/ui/components/HoldToTalkMicButton.kt` and verify state animation behavior.
- [x] 2.2 Implement `TouchTargetRow` container enforcing min 48dp height with `@Preview` functions under `composeApp/src/commonMain/kotlin/com/marvol/shoppinglist/ui/components/TouchTargetRow.kt` and verify layout bounds.
- [x] 2.3 Implement `CategoryHeaderPill` (24dp pill shape with caption/overline typography and `@Preview` functions) under `composeApp/src/commonMain/kotlin/com/marvol/shoppinglist/ui/components/CategoryHeaderPill.kt` and verify rendering.
- [x] 2.4 Implement `UndoSnackbarBanner` and `UndoSnackbarHost` (5-second auto-dismiss undo notification banner with `@Preview` functions) under `composeApp/src/commonMain/kotlin/com/marvol/shoppinglist/ui/components/UndoSnackbarBanner.kt` and verify auto-dismiss state.
- [x] 2.5 Implement `ShoppingListDialog` container (28dp rounded corners with `@Preview` functions) under `composeApp/src/commonMain/kotlin/com/marvol/shoppinglist/ui/components/ShoppingListDialog.kt` and verify surface styling.

## 3. Component Verification & Build Validation

- [x] 3.1 Implement a Compose preview/showcase composable with light/dark `@Preview` functions demonstrating all theme tokens, typography scales, light/dark themes, and component primitives in `commonMain`, and verify project builds cleanly via `./gradlew :composeApp:assembleDebug`.
