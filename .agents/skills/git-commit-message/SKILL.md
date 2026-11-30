---
name: git-commit-message
description: |
  Rules and conventions for generating clear, standardized, conventional Git commit messages and descriptions. Use this skill whenever writing commit messages, drafting commit summaries, reviewing staged changes for commits, or phrasing git commit history entries. Trigger on phrases like "commit", "commit message", "draft commit", "git commit", or "commit description".
---

# Git Commit Message Guidelines

## Structure

Follow the Conventional Commits specification:

```
<type>(<scope>): <short imperative summary>

[optional body: detail WHAT and WHY]

[optional footer: breaking changes]
```

---

## 1. Commit Types

- **`feat`**: A new feature, UI screen, or capability.
- **`fix`**: A bug fix, correction, or crash resolution.
- **`refactor`**: Code restructuring without changing external behavior or adding features.
- **`style`**: Formatting, line breaks, whitespace, or minor cleanup (no logic changes).
- **`docs`**: Documentation, KDoc, or README changes.
- **`test`**: Adding, updating, or fixing unit, integration, or UI tests.
- **`chore`**: Gradle updates, build script modifications, CI/CD, or project maintenance.
- **`perf`**: Performance optimizations (recomposition fixes, memory optimizations, caching).

---

## 2. Recommended Scopes

Use precise scopes matching the module or layer being modified:

- **`ui`** — Composables, design system, themes, layouts
- **`presentation`** — ViewModels, MVI States/Actions, UI event handlers
- **`domain`** — Use cases, domain models, repository interfaces
- **`data`** — Repository implementations, data sources, Room DB, Ktor/Retrofit API
- **`navigation`** — Routes, nav hosts, screen transitions
- **`di`** — Koin or DI modules
- **`deps`** — Dependency updates (`libs.versions.toml`, Gradle plugins)
- **`build`** — Gradle build files, ProGuard/R8 rules, manifest configurations

If a commit touches multiple scopes significantly, omit the scope or use the primary area of impact.

---

## 3. Subject Line Rules

1. **Imperative Mood**: Use imperative verbs ("add", "fix", "refactor", "update", "remove"), never past tense ("added", "fixed") or present continuous ("adding").
2. **Capitalization**: Lowercase after the scope prefix (e.g., `feat(ui): add item list` not `feat(ui): Add item list`).
3. **Length**: Keep under 50–72 characters.
4. **No Period**: Do not end the subject line with a period `.`.

### Examples
- `feat(ui): add shopping list item swipe actions`
- `fix(data): resolve database migration crash on fallback`
- `refactor(presentation): simplify StateFlow collection in main view model`
- `chore(deps): update Koin to 3.5.3`

---

## 4. Body Guidelines (Detailed Commit Descriptions)

Include a body when the change requires context or involves multiple components:

1. **Separate from Subject**: Always include a blank line after the subject line.
2. **Focus on What & Why**: Explain **what** was changed and **why** the decision was made (not just a verbatim code diff).
3. **Use Bullet Points**: Use concise bullet points for distinct sub-changes.
4. **Line Length**: Wrap body text around 72 characters for readable terminal output.

### Example with Body

```
feat(presentation): implement item purchase toggle flow

Add action and state handler for toggling shopping list item completion status.
Persist state change to database and emit updated list stream.

- Add `OnToggleItemPurchased` action to `ShoppingListAction`
- Update `ShoppingListViewModel` to handle purchase state toggle
- Persist purchase status via `ItemRepository`
```

---

## 5. Breaking Changes

If a change introduces a breaking API or architectural change, specify it clearly in the body or footer:

```
BREAKING CHANGE: <description of breaking change and migration path>
```
