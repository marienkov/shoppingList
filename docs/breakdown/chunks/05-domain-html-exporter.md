# Offline HTML checklist generator

| | |
|---|---|
| ID | `domain-html-exporter` |
| Area | Domain Logic |
| Size | S |
| Wave | 2 |
| Status | Pending |
| Depends on | `domain-core` (`ShoppingList`, `ShoppingItem`, `Category`) |
| Unlocks | `feature-list-editor` |

## Surface units
- Offline HTML Checklist Page (`Recipient page (HTML file).png`)

## Goal
Implement `HtmlExporter` in pure Kotlin to generate single-file offline HTML checklists with inline CSS/JS and progressive enhancement.

## In scope
- Building HTML document string: `<List name> – shared <date>`, progress bar, category-grouped static items, and strike-through styling.
- Inline CSS variables adhering to light/dark themes.
- Inline vanilla JS for interactive item ticking, progress bar calculation, and `localStorage` persistence under a per-export ID.
- Static fallback banner visible when JavaScript execution is disabled by the webview.

## Out of scope
- File disk IO or native share sheet invocation (`platform-share-interface`, `android-share-impl`, `ios-share-impl`).

## Builds on
- Domain models from `domain-core`.

## Provides
- `HtmlExporter.generate(list, items, categories): String` function used by `feature-list-editor`.

## Done when
- Unit tests verify generated HTML string content, static fallback text, CSS variables, and per-export ID generation.

## Decisions from the breakdown
- Ticked items on recipient page are struck through in-place and never hidden or reordered.
- Single self-contained HTML file without external CDN links or external assets.

## Open questions for the deep-dive session
- Testing HTML file rendering in iOS Files and webviews.
