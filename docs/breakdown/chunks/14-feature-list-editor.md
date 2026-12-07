# List Editor screen & voice hold-to-talk integration

| | |
|---|---|
| ID | `feature-list-editor` |
| Area | KMP UI & Presentation |
| Size | L |
| Wave | 5 |
| Status | Pending |
| Depends on | `feature-my-lists`, `domain-html-exporter`, `platform-speech-interface`, `platform-share-interface` |
| Unlocks | none |

## Surface units
- Empty State Screen (`Empty state.png`)
- List Editor Screen (`List editor.png`)
- Item Deleted – Undo Banner (`Item deleted – Undo.png`)
- Microphone Permission Denied Banner (`Microphone permission denied.png`)

## Goal
Implement the comprehensive List Editor screen & ViewModel integrating voice hold-to-talk dictation, text typing, store-walk category grouping, item reordering, item deletion with Undo, category reassignment menu, permission denied banner, and HTML checklist export action.

## Size justification (L)
- This chunk is size L because it brings together voice recognition flow, text typing, drag-reordering, category reassignment, deletion undo state, and native HTML file export into a single cohesive interactive screen. Splitting UI components into separate chunks would introduce artificial intermediate states that cannot be standalone-verified.

## In scope
- `ListEditorViewModel` managing list items, categories, hold-to-talk mic state, typing input, and HTML export.
- Category-grouped item list rendering in store-walk fixed order (*Fruit & Vegetables* → *Bakery* → *Dairy* → *Meat & Fish* → *Household* → *Other*).
- 64dp Hold-to-Talk Mic button integration: holding mic records single utterance, adds item highlighted, with ~0.5s audio tail buffer.
- Manual text field typing fallback.
- Tapping item opens category selection menu; choosing category updates `LearnedCategory` override.
- Drag-and-drop item reordering within the same category.
- Item deletion with 5-second Undo snackbar.
- Permission denied banner/dialog directing user to Settings while keeping typing active.
- Share button triggering `HtmlExporter` string generation and invoking native `ShareSheet`.

## Out of scope
- Platform speech implementation (`android-speech-impl`, `ios-speech-impl`).
- Platform share sheet implementation (`android-share-impl`, `ios-share-impl`).

## Builds on
- `feature-my-lists`, `domain-html-exporter`, `platform-speech-interface`, and `platform-share-interface`.

## Provides
- Complete List Editor feature screen and end-to-end shopping list creation and export flow.

## Done when
- UI & E2E integration tests verify voice and typed item addition, category assignment, drag reordering, deletion Undo, and HTML share sheet triggering.

## Decisions from the breakdown
- Spoken/typed items are preserved exactly (no quantity parsing or unit normalization).
- Category reordering is fixed in store-walk order; items can be reordered only within their category.
- Share sheet opens native export with short recommendation text.

## Open questions for the deep-dive session
- Drag-and-drop reorder gesture ergonomics on Compose Multiplatform iOS.
