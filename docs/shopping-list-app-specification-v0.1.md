# Shopping List App – Specification v0.1

Draft · 2026-12-03 · Wireframes: https://claude.ai/artifact/H23SSBiFDmuEckkxHBJUeH

This document is meant to be pasted into future discussions as context. Every item is tagged **Decided** (the owner stated it) or **Proposed** (suggested during the discussion, not yet confirmed). Untagged text is description.

## 1. Summary

A Kotlin Multiplatform app for Android and iOS with a Compose Multiplatform UI. The user builds a shopping list by voice, one item at a time, and shares it as an offline HTML checklist that the recipient opens in a browser and ticks off while shopping. No backend and no accounts; everything happens on the device.

- Target users (Decided): a couple or family sharing a household.
- Purpose (Decided): portfolio and learning first, with possible later publication on Google Play and the App Store. Free at launch.
- Languages for voice input (Decided): Ukrainian and English, extensible later.

## 2. Scope

**MVP (Decided):** create a list by voice, generate the HTML page, share it, and let the recipient select and deselect items.

**Also in the MVP (Decided during the discussion):** typing items as an alternative, editing item text and category, a My lists screen with named lists that can be reopened, edited and shared again, a Settings screen with the language, and a splash screen.

**Also in the MVP (Proposed):** deleting items and lists with Undo, an empty state, a microphone-permission-denied state, and a Reset button for learned categories.

**Out of scope for now (Decided):** accounts, any backend, Firebase configuration, syncing, the sender seeing the recipient's ticks, quantity parsing, unit normalization, merging duplicate items, dragging items between categories, continuous dictation or a lock gesture, remote speech recognition, on-device LLM parsing, extra HTML page styles, and extra languages.

## 3. Decision log (all Decided)

- Platform speech recognition for the MVP, local first; remote recognition and Vosk/Whisper only later.
- Hold-to-talk mic: one item per press. Each item appears after the press ends. Further items can be added at any time.
- The dictation language is chosen manually, globally, on a separate Settings screen. There is no language switch on the list screen.
- Items are kept exactly as spoken (for example "5 apples", "chicken meat 1 kilo"). No quantity parsing, no unit normalization.
- Category dictionary built by the owner, per language, matched by prefix, with longest matching prefix winning.
- The dictionary is self-improving: the user can change an item's category and the app saves it.
- Changing a category is done by tapping the item and choosing from a menu. No dragging across categories for now.
- Lists are living documents: the user edits any list, regenerates the HTML and shares it again. A re-share always produces a new file.
- File name and page title contain the list name and the date shared.
- Ticked items on the recipient's page are struck through in place and never hidden or moved.
- Architecture: shared domain, data, presentation and UI (Compose Multiplatform on both platforms). No Firebase for now.

* Category order is fixed for the MVP, in a store-walk order (fruit and vegetables, bakery, dairy, meat and fish, household, other). Customizing it comes later.
* The app's interface language follows the system language (Ukrainian or English, English as the fallback). The dictation language is a separate setting.
* Category lookup searches the dictionaries of both languages whatever the dictation language is. Learned categories are shared across languages.
* Persistence uses Room KMP (check that the current version supports the iOS target).
* If offline Ukrainian recognition is unavailable on a device, the app falls back to the online recognizer, and shows a clear message when there is neither a language pack nor a network.
* The share sheet sends a short text with the file, suggesting to open it in a browser to tick items.

## 4. Functional requirements

### 4.1 Voice input

- A large mic button in the bottom bar of the list editor, next to a text field. The user holds the button and says one item; releasing it adds the item as a new row, highlighted until the user leaves the screen. (Decided)
- The recognizers are the platform ones (Android `SpeechRecognizer`, iOS Speech framework) behind a shared interface. Local recognition first. (Decided)
- The user can fix a misheard item by typing, or by re-recording that single item. (Decided)
- Keep listening for about half a second after release so the last word is not cut off. (Proposed)
- A first-use hint "Hold to speak" is shown, and a plain tap on the mic shows it again. (Proposed)
- Screen-reader users get an alternative to holding, for example an action "dictate one item". (Proposed)
- Risk: offline Ukrainian recognition depends on the device and downloaded language packs. If offline recognition is unavailable, the app falls back to the online recognizer and shows a clear message when there is neither a language pack nor a network. (Decided)

### 4.2 Items

An item is the text exactly as spoken or typed, assigned to a category. Duplicates are not merged and quantities are not parsed.

### 4.3 Categories and the dictionary

- The built-in dictionary maps word prefixes (stems) to categories, one dictionary per language, curated by the owner. Lookup searches both dictionaries whatever the dictation language is, and learned categories are shared across languages. (Decided)
- Matching key: take the item text, make it lowercase, and remove digits and a small stop-list of unit and filler words (for example kg, kilo, gr, of, some, and Ukrainian equivalents). The original text is kept for display. (Decided)
- Lookup order: a learned phrase for the same key first (Proposed), then the bundled dictionary by longest matching prefix (Decided). No match puts the item in "Other".
- When the user changes an item's category, the app saves it under the matching key (the whole phrase minus digits and unit words). (Decided)
- Items can be reordered by dragging within their category only. Categories themselves appear in a fixed store-walk order (fruit and vegetables, bakery, dairy, meat and fish, household, other); customizing the order comes later. (Decided)
- Settings contains a "Learned categories" row with a Reset button, so a wrong correction can be undone. (Proposed)

### 4.4 Lists

- My lists shows each list's name, item count and last-edited date, with a "+ New list" action. Lists can be named. (Decided)
- Opening a list edits it in place; there is no completion state on the creator's side. (Decided)
- Delete (and rename or duplicate for lists) through swipe or long-press. Deleting shows a snackbar with Undo for about five seconds. (Proposed)

### 4.5 Sharing

- Each share generates a new HTML file and opens the system share sheet (WhatsApp, email and so on), with a short text suggesting to open the file in a browser to tick items. (Decided)
- File name and `<title>`: `<List name> – shared <date>`, for example `Weekly-groceries_2026-12-02.html`. (Decided)
- The sender never sees what the recipient ticked. (Decided)

### 4.6 Settings and splash

- Settings: dictation language (Ukrainian or English), global and separate from the interface language, which follows the system language (English as the fallback). (Decided)
- Splash: built with the platform launch mechanisms (Android SplashScreen API, iOS launch screen), using the app icon and background color, without custom text or an artificial delay. (Proposed)

## 5. The HTML page

- A single self-contained file with no external resources, working offline. (Decided)
- The list is rendered as plain static markup, and JavaScript only adds ticking, so a viewer that does not run scripts still shows a readable list. (Proposed)
- A visible hint at the top, shown only when JavaScript is not running, tells the recipient to open the file in a browser. (Decided)
- Selections are stored in `localStorage` under a per-export id, so reopening the page restores them. A new export is a new file with fresh ticks. (Decided)
- Ticked items are struck through in place. A progress bar shows how many are done. (Decided)
- Styling uses CSS variables and follows the system light or dark mode, so more styles (light, dark, fancy) can be added later. (Decided as a future goal)
- Spike results: the test page works in Chrome on Android. WhatsApp's in-app viewer does not run it, which the owner accepts. iOS is not verified yet; it needs a test on a real iPhone through WhatsApp, Mail and Files.

## 6. Screens (see the wireframes)

Splash, My lists, Empty state, List editor, Microphone permission denied, Item deleted with Undo, Settings, Recipient page (HTML), and a Design tokens reference.

## 7. Architecture

- Kotlin Multiplatform with Compose Multiplatform for the UI on both platforms; domain, data, presentation (ViewModel) and UI are shared. (Decided)
- Platform-specific code through `expect/actual`: speech recognition, the share sheet and file sharing, permissions, and the splash and launch screen. (Proposed)
- Pure Kotlin, unit-tested modules (Proposed): `CategoryResolver` (key cleaning, learned phrases, longest-prefix lookup) and `HtmlExporter` (string generation of the page).
- Speech interface (Proposed): `SpeechRecognizer.listen(language): Flow<SpeechEvent>` with `Partial`, `Utterance` and `Error` events. In hold-to-talk mode each press yields one `Utterance`.
- Local database for lists, items and learned categories. The library is Room KMP; check that the current version supports the iOS target. (Decided)

### Data model (Proposed)

- ShoppingList: id, name, createdAt, updatedAt
- ShoppingItem: id, listId, text, categoryId, position, createdAt
- Category: id, display name per language, sort order
- LearnedCategory: matchKey, categoryId, updatedAt
- AppSettings: dictationLanguage

## 8. Platform and UX requirements (Proposed)

- Touch targets at least 48 px (dp). Row heights 48 to 52.
- Edge-to-edge layout that respects safe areas and keyboard insets, so the bottom bar rises above the keyboard.
- Support the system dark theme.
- Permissions: Android `RECORD_AUDIO`; iOS microphone and speech recognition (two prompts). A denied permission shows the dialog from the wireframes and keeps typing available.
- Support larger text sizes without clipping.
- Platform icons where cheap: the share icon and the back icon differ between Android and iOS.

## 9. Design tokens (summary)

Full reference on the Design tokens artboard of the wireframes. Light values, with a proposed dark set:

- Colors: bg #fbfaf7, surface #ffffff, surface-alt #eef3ef, text #1d2420, text-muted #5f6a64, line #e2e0d8, accent #2f6b4f, on-accent #ffffff, new-highlight #e6f1ea, danger #a23b2a.
- Type: Display 28/700, Title 22/700, Subtitle 20/600, Card title 18/600, Body 17/400, Secondary 14/400, Overline 13/600 caps, Caption 12/400.
- Spacing: 4, 8, 12, 16, 20, 24, 32. Radius: 14 (cards), 24 to 28 (pills), 28 (dialogs). Border 1. Mic button 64.

## 10. Open tests, tasks and risks

1. The HTML file on iOS (WhatsApp, Mail, Files) is untested: test it on a real iPhone.
2. Offline Ukrainian speech recognition: test availability on real devices (the fallback is decided).
3. The app name (the wireframes use a placeholder).
4. The stop-list of unit and filler words, per language (owner task).
5. A wrong correction could pollute the learned dictionary; the Reset button is the mitigation.
6. Recipients who tap the file in WhatsApp land in a viewer that cannot run it; the hint at the top of the page and the text sent with the file are the mitigations.
7. Compose Multiplatform on iOS: check the swipe-back gesture and keyboard behavior feel native enough.
8. Publishing on the App Store requires a paid developer membership.

## 11. Future ideas

More HTML styles, more languages, remote speech recognition (Vosk or Whisper are free to use but add app size and integration work), an optional on-device LLM for parsing, unit normalization and duplicate merging, dragging across categories, and Firebase for app configuration.
