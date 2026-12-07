# My Lists screen & list management

| | |
|---|---|
| ID | `feature-my-lists` |
| Area | KMP UI & Presentation |
| Size | M |
| Wave | 4 |
| Status | Pending |
| Depends on | `ui-nav-shell` |
| Unlocks | `feature-list-editor` |

## Surface units
- My Lists Screen (`My lists.png`)

## Goal
Implement the My Lists overview screen, "+ New list" creation, edit in-place, rename/duplicate, and swipe/long-press deletion with 5-second Undo snackbar.

## In scope
- `MyListsViewModel` observing saved lists from `kmp-db`.
- UI list of cards displaying list name, item count, and last edited date.
- "+ New list" button creating a new named list and navigating to List Editor.
- List rename/duplicate actions via long-press or menu.
- Swipe-to-delete action triggering 5-second Undo snackbar before permanent deletion.

## Out of scope
- List Editor detail screen items and voice dictation (`feature-list-editor`).

## Builds on
- `ui-nav-shell` and `kmp-db` repositories.

## Provides
- My Lists screen composable and list management flows.

## Done when
- UI integration tests verify list listing, creation, renaming, deletion, and Undo restoration.

## Decisions from the breakdown
- Opening a list edits it in place (no completed/archived list state).
- Deleting a list shows a 5-second Undo snackbar.

## Open questions for the deep-dive session
- Default automatic naming convention for new lists (e.g. "Shopping list 1" or date-based name).
