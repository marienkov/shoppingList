# Screens & Wireframes

The wireframe PNGs located in `./ui/` define the target UI flows and design language for the Shopping List app.

## Target Screens & Specifications

1. **Splash screen** (`Splash screen.png`)
   - Platform launch mechanisms (SplashScreen API / launch screen) using app icon & theme.

2. **My lists** (`My lists.png`)
   - Overview of saved lists (name, item count, last edited date).
   - "+ New list" action.
   - Edit list name in place.
   - Swipe/long-press delete with 5-second Undo snackbar.

3. **Empty state** (`Empty state.png`)
   - Guidance screen when a list editor has no items.

4. **List editor** (`List editor.png`)
   - Category-grouped items.
   - Manual text input field.
   - Prominent 64dp hold-to-talk mic button.

5. **Item deleted – Undo** (`Item deleted – Undo.png`)
   - 5-second Undo snackbar banner.

6. **Microphone permission denied** (`Microphone permission denied.png`)
   - Graceful permission dialog directing to Settings, keeping manual typing available.

7. **Settings** (`Settings.png`)
   - Dictation language selector (Ukrainian / English) & "Reset Learned Categories" action.

8. **Recipient page (HTML file)** (`Recipient page (HTML file).png`)
   - Single-file offline HTML checklist with progress bar, category grouping, strike-through items, and `localStorage` state persistence.

9. **Design tokens** (`Design tokens.png`)
   - Complete token design reference.
